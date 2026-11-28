package p574c3;

import androidx.glance.appwidget.protobuf.AbstractC9100l;
import androidx.glance.appwidget.protobuf.C9053A;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p215K2.C3111b;
import p215K2.C3138o0;
import p215K2.InterfaceC3116d0;

/* JADX INFO: renamed from: c3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10132l implements InterfaceC3116d0<C10126f> {

    /* JADX INFO: renamed from: a */
    public static final C10132l f37127a = new C10132l();

    /* JADX INFO: renamed from: b */
    public static final C10126f f37128b;

    static {
        C10126f c10126fM14647u = C10126f.m14647u();
        C19981l.m26524f(c10126fM14647u, "getDefaultInstance(...)");
        f37128b = c10126fM14647u;
    }

    @Override // p215K2.InterfaceC3116d0
    /* JADX INFO: renamed from: a */
    public final Unit mo4914a(Object obj, C3138o0 c3138o0) throws IOException {
        C10126f c10126f = (C10126f) obj;
        c10126f.getClass();
        int iMo12469e = c10126f.mo12469e(null);
        Logger logger = AbstractC9100l.f31800b;
        if (iMo12469e > 4096) {
            iMo12469e = 4096;
        }
        AbstractC9100l.d dVar = new AbstractC9100l.d(c3138o0, iMo12469e);
        c10126f.mo12410b(dVar);
        if (dVar.f31805f > 0) {
            dVar.m12649I();
        }
        return Unit.f64582a;
    }

    @Override // p215K2.InterfaceC3116d0
    /* JADX INFO: renamed from: b */
    public final C10126f mo4915b() {
        return f37128b;
    }

    @Override // p215K2.InterfaceC3116d0
    /* JADX INFO: renamed from: c */
    public final Object mo4916c(FileInputStream fileInputStream) throws C3111b {
        try {
            return C10126f.m14648x(fileInputStream);
        } catch (C9053A e10) {
            throw new C3111b("Cannot read proto.", e10);
        }
    }
}
