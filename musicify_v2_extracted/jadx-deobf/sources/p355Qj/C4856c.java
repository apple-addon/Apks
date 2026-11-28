package p355Qj;

import fi.EnumC18475a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p334Pj.EnumC4675a;
import p334Pj.InterfaceC4694t;
import p334Pj.InterfaceC4696v;
import p376Rj.AbstractC5492g;
import p376Rj.C5510y;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Qj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4856c<T> extends AbstractC5492g<T> {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f16277f = AtomicIntegerFieldUpdater.newUpdater(C4856c.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4696v<T> f16278d;

    /* JADX INFO: renamed from: e */
    public final boolean f16279e;

    public /* synthetic */ C4856c(InterfaceC4696v interfaceC4696v, boolean z10) {
        this(interfaceC4696v, z10, C18311f.f58862a, -3, EnumC4675a.SUSPEND);
    }

    @Override // p376Rj.AbstractC5492g, p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super T> interfaceC4866h, Continuation<? super Unit> continuation) {
        if (this.f18716b != -3) {
            Object objCollect = super.collect(interfaceC4866h, continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
        boolean z10 = this.f16279e;
        if (z10 && f16277f.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
        Object objM7107a = C4872k.m7107a(interfaceC4866h, this.f16278d, z10, continuation);
        return objM7107a == EnumC18475a.COROUTINE_SUSPENDED ? objM7107a : Unit.f64582a;
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: e */
    public final String mo7101e() {
        return "channel=" + this.f16278d;
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: f */
    public final Object mo7099f(InterfaceC4694t<? super T> interfaceC4694t, Continuation<? super Unit> continuation) {
        Object objM7107a = C4872k.m7107a(new C5510y(interfaceC4694t), this.f16278d, this.f16279e, continuation);
        return objM7107a == EnumC18475a.COROUTINE_SUSPENDED ? objM7107a : Unit.f64582a;
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: g */
    public final AbstractC5492g<T> mo7100g(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return new C4856c(this.f16278d, this.f16279e, interfaceC18310e, i10, enumC4675a);
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: i */
    public final InterfaceC4864g<T> mo7102i() {
        return new C4856c(this.f16278d, this.f16279e);
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: j */
    public final InterfaceC4696v<T> mo7103j(InterfaceC4052G interfaceC4052G) {
        if (this.f16279e && f16277f.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
        return this.f18716b == -3 ? this.f16278d : super.mo7103j(interfaceC4052G);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4856c(InterfaceC4696v<? extends T> interfaceC4696v, boolean z10, InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        super(interfaceC18310e, i10, enumC4675a);
        this.f16278d = interfaceC4696v;
        this.f16279e = z10;
    }
}
