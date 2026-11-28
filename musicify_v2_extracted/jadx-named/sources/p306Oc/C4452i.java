package p306Oc;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: Oc.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4452i implements C4450g.d<InputStream> {
    @Override // p306Oc.C4450g.d
    /* JADX INFO: renamed from: a */
    public final Class<InputStream> mo6780a() {
        return InputStream.class;
    }

    @Override // p306Oc.C4450g.d
    /* JADX INFO: renamed from: b */
    public final void mo6781b(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // p306Oc.C4450g.d
    /* JADX INFO: renamed from: c */
    public final InputStream mo6782c(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }
}
