package I;

import com.apple.android.music.playback.BR;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: I.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", l = {BR.numOfItems}, m = "invokeSuspend", v = 1)
public final class C1229b extends p150gi.i implements p308oi.l<Continuation<? super C1245j<Object, AbstractC1262s>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1253n f6704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.B f6705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1231c<Object, AbstractC1262s> f6707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1271w0 f6709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f6710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<C1231c<Object, AbstractC1262s>, Unit> f6711h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1229b(C1231c c1231c, Object obj, C1271w0 c1271w0, long j10, p308oi.l lVar, Continuation continuation) {
        super(1, continuation);
        this.f6707d = c1231c;
        this.f6708e = obj;
        this.f6709f = c1271w0;
        this.f6710g = j10;
        this.f6711h = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C1229b(this.f6707d, this.f6708e, this.f6709f, this.f6710g, this.f6711h, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super C1245j<Object, AbstractC1262s>> continuation) {
        return ((C1229b) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        C1253n c1253n;
        kotlin.jvm.internal.B b10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f6706c;
        final C1231c<Object, AbstractC1262s> c1231c = this.f6707d;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                c1231c.f6717c.f6804c = (V) c1231c.f6715a.a().invoke(this.f6708e);
                C1271w0 c1271w0 = this.f6709f;
                c1231c.f6719e.setValue(c1271w0.f6917c);
                c1231c.f6718d.setValue(Boolean.TRUE);
                C1253n<Object, V> c1253n2 = c1231c.f6717c;
                final C1253n c1253n3 = new C1253n(c1253n2.f6802a, c1253n2.f6803b.getValue(), Gj.r.e(c1253n2.f6804c), c1253n2.f6805d, Long.MIN_VALUE, c1253n2.f6807f);
                final kotlin.jvm.internal.B b11 = new kotlin.jvm.internal.B();
                long j10 = this.f6710g;
                final p308oi.l<C1231c<Object, AbstractC1262s>, Unit> lVar = this.f6711h;
                p308oi.l lVar2 = new p308oi.l() { // from class: I.a
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        C1247k c1247k = (C1247k) obj2;
                        C1231c c1231c2 = c1231c;
                        C1269v0.i(c1247k, c1231c2.f6717c);
                        p506z0.C0 c10 = c1247k.f6784e;
                        Object objA = C1231c.a(c1231c2, c10.getValue());
                        boolean zC = kotlin.jvm.internal.l.c(objA, c10.getValue());
                        p308oi.l lVar3 = lVar;
                        if (!zC) {
                            c1231c2.f6717c.f6803b.setValue(objA);
                            c1253n3.f6803b.setValue(objA);
                            if (lVar3 != null) {
                                lVar3.invoke(c1231c2);
                            }
                            c1247k.a();
                            b11.f62965a = true;
                        } else if (lVar3 != null) {
                            lVar3.invoke(c1231c2);
                        }
                        return Unit.f62964a;
                    }
                };
                this.f6704a = c1253n3;
                this.f6705b = b11;
                this.f6706c = 1;
                if (C1269v0.b(c1253n3, c1271w0, j10, lVar2, this) == aVar) {
                    return aVar;
                }
                c1253n = c1253n3;
                b10 = b11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b10 = this.f6705b;
                c1253n = this.f6704a;
                p020ai.r.b(obj);
            }
            EnumC1243i enumC1243i = b10.f62965a ? EnumC1243i.BoundReached : EnumC1243i.Finished;
            C1231c.b(c1231c);
            return new C1245j(c1253n, enumC1243i);
        } catch (CancellationException e10) {
            C1231c.b(c1231c);
            throw e10;
        }
    }
}
