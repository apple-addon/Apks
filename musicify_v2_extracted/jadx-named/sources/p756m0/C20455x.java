package p756m0;

import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p419U0.C6544d;

/* JADX INFO: renamed from: m0.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20455x<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20448q f66461a;

    public C20455x(C20448q c20448q) {
        this.f66461a = c20448q;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        C6544d c6544d = (C6544d) obj;
        C20448q c20448q = this.f66461a;
        if (c6544d == null) {
            c20448q.f66393f.m25096a();
            return Unit.f64582a;
        }
        c20448q.f66393f.m25097b();
        Unit unit = Unit.f64582a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return unit;
    }
}
