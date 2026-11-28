package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.File;
import java.io.IOException;
import p303od.w;

/* JADX INFO: renamed from: zd.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7074o extends T<File> {
    public C7074o() {
        super(File.class);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        fVar.o0(((File) obj).getAbsolutePath());
    }
}
