package p306Oc;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: Oc.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4451h implements C4450g.d<ParcelFileDescriptor> {
    @Override // p306Oc.C4450g.d
    /* JADX INFO: renamed from: a */
    public final Class<ParcelFileDescriptor> mo6780a() {
        return ParcelFileDescriptor.class;
    }

    @Override // p306Oc.C4450g.d
    /* JADX INFO: renamed from: b */
    public final void mo6781b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        parcelFileDescriptor.close();
    }

    @Override // p306Oc.C4450g.d
    /* JADX INFO: renamed from: c */
    public final ParcelFileDescriptor mo6782c(File file) throws FileNotFoundException {
        return ParcelFileDescriptor.open(file, 268435456);
    }
}
