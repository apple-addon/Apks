package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements com.bumptech.glide.load.data.e<android.os.ParcelFileDescriptor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.InternalRewinder f52425a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class InternalRewinder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.ParcelFileDescriptor f52426a;

        public InternalRewinder(android.os.ParcelFileDescriptor r1) {
                r0 = this;
                r0.<init>()
                r0.f52426a = r1
                return
        }

        public android.os.ParcelFileDescriptor rewind() throws java.io.IOException {
                r4 = this;
                android.os.ParcelFileDescriptor r4 = r4.f52426a
                java.io.FileDescriptor r0 = r4.getFileDescriptor()     // Catch: android.system.ErrnoException -> Le
                int r1 = android.system.OsConstants.SEEK_SET     // Catch: android.system.ErrnoException -> Le
                r2 = 0
                android.system.Os.lseek(r0, r2, r1)     // Catch: android.system.ErrnoException -> Le
                return r4
            Le:
                r4 = move-exception
                java.io.IOException r0 = new java.io.IOException
                r0.<init>(r4)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.bumptech.glide.load.data.e.a<android.os.ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.e.a
        public final java.lang.Class<android.os.ParcelFileDescriptor> a() {
                r0 = this;
                java.lang.Class<android.os.ParcelFileDescriptor> r0 = android.os.ParcelFileDescriptor.class
                return r0
        }

        @Override // com.bumptech.glide.load.data.e.a
        public final com.bumptech.glide.load.data.e<android.os.ParcelFileDescriptor> b(android.os.ParcelFileDescriptor r1) {
                r0 = this;
                android.os.ParcelFileDescriptor r1 = (android.os.ParcelFileDescriptor) r1
                com.bumptech.glide.load.data.ParcelFileDescriptorRewinder r0 = new com.bumptech.glide.load.data.ParcelFileDescriptorRewinder
                r0.<init>(r1)
                return r0
        }
    }

    public ParcelFileDescriptorRewinder(android.os.ParcelFileDescriptor r2) {
            r1 = this;
            r1.<init>()
            com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder r0 = new com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder
            r0.<init>(r2)
            r1.f52425a = r0
            return
    }

    @Override // com.bumptech.glide.load.data.e
    public final android.os.ParcelFileDescriptor a() throws java.io.IOException {
            r0 = this;
            com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder r0 = r0.f52425a
            android.os.ParcelFileDescriptor r0 = r0.rewind()
            return r0
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
            r0 = this;
            return
    }

    public final android.os.ParcelFileDescriptor c() throws java.io.IOException {
            r0 = this;
            com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder r0 = r0.f52425a
            android.os.ParcelFileDescriptor r0 = r0.rewind()
            return r0
    }
}
