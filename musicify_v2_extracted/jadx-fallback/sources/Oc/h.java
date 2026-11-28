package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Oc.g.d<android.os.ParcelFileDescriptor> {
    @Override // Oc.g.d
    public final java.lang.Class<android.os.ParcelFileDescriptor> a() {
            r0 = this;
            java.lang.Class<android.os.ParcelFileDescriptor> r0 = android.os.ParcelFileDescriptor.class
            return r0
    }

    @Override // Oc.g.d
    public final void b(android.os.ParcelFileDescriptor r1) throws java.io.IOException {
            r0 = this;
            android.os.ParcelFileDescriptor r1 = (android.os.ParcelFileDescriptor) r1
            r1.close()
            return
    }

    @Override // Oc.g.d
    public final android.os.ParcelFileDescriptor c(java.io.File r1) throws java.io.FileNotFoundException {
            r0 = this;
            r0 = 268435456(0x10000000, float:2.524355E-29)
            android.os.ParcelFileDescriptor r0 = android.os.ParcelFileDescriptor.open(r1, r0)
            return r0
    }
}
