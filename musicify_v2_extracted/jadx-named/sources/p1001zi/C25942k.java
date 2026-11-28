package p1001zi;

import bi.C10085x;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: zi.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25942k implements InterfaceC25939h {

    /* JADX INFO: renamed from: a */
    public static final C25942k f89517a = new C25942k();

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Member mo32297a() {
        return null;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: b */
    public final List<Type> mo32298b() {
        return C10085x.f36819a;
    }

    @Override // p1001zi.InterfaceC25939h
    /* JADX INFO: renamed from: c */
    public final boolean mo32299c() {
        return false;
    }

    @Override // p1001zi.InterfaceC25939h
    public final Object call(Object[] args) {
        C19981l.m26525g(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // p1001zi.InterfaceC25939h
    public final Type getReturnType() {
        Class TYPE = Void.TYPE;
        C19981l.m26524f(TYPE, "TYPE");
        return TYPE;
    }
}
