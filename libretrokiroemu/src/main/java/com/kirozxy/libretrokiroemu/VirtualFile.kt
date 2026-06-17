package com.kirozxy.libretrokiroemu

import android.os.ParcelFileDescriptor

data class VirtualFile(val virtualPath: String, val fileDescriptor: ParcelFileDescriptor)
