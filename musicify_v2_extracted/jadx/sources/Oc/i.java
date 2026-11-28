package Oc;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements g.d<InputStream> {
    @Override // Oc.g.d
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // Oc.g.d
    public final void b(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // Oc.g.d
    public final InputStream c(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }
}
