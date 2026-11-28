package p052c6;

import Gj.A;
import Z5.f;
import Z5.o;
import android.webkit.MimeTypeMap;
import java.io.File;
import kotlin.coroutines.Continuation;
import p178i6.k;
import wk.l;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f36577a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements h.a<File> {
        @Override // c6.h.a
        public final h a(Object obj, k kVar) {
            return new i((File) obj);
        }
    }

    public i(File file) {
        this.f36577a = file;
    }

    @Override // p052c6.h
    public final Object a(Continuation<? super g> continuation) {
        String str = z.f82455b;
        File file = this.f36577a;
        o oVar = new o(z.a.b(file), l.f82434a, null, null);
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String name = file.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        return new m(oVar, singleton.getMimeTypeFromExtension(A.f0('.', name, "")), f.DISK);
    }
}
