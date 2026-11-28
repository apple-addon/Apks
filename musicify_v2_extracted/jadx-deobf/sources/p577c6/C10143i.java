package p577c6;

import android.webkit.MimeTypeMap;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p523Z5.C8228o;
import p523Z5.EnumC8219f;
import p688i6.C19106k;
import p939wk.AbstractC24748l;
import p939wk.C24762z;

/* JADX INFO: renamed from: c6.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10143i implements InterfaceC10142h {

    /* JADX INFO: renamed from: a */
    public final File f37145a;

    /* JADX INFO: renamed from: c6.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC10142h.a<File> {
        @Override // p577c6.InterfaceC10142h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC10142h mo14673a(Object obj, C19106k c19106k) {
            return new C10143i((File) obj);
        }
    }

    public C10143i(File file) {
        this.f37145a = file;
    }

    @Override // p577c6.InterfaceC10142h
    /* JADX INFO: renamed from: a */
    public final Object mo14672a(Continuation<? super AbstractC10141g> continuation) {
        String str = C24762z.f84300b;
        File file = this.f37145a;
        C8228o c8228o = new C8228o(C24762z.a.m30849b(file), AbstractC24748l.f84279a, null, null);
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String name = file.getName();
        C19981l.m26524f(name, "getName(...)");
        return new C10147m(c8228o, singleton.getMimeTypeFromExtension(C1708A.m2875f0('.', name, "")), EnumC8219f.DISK);
    }
}
