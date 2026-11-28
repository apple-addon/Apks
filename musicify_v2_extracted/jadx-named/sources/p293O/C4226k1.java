package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p295O1.C4305s;
import p663h1.C18862b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1", m24904f = "Scrollable.kt", m24905l = {833, 836, 839}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4226k1 extends AbstractC18781i implements InterfaceC21237p<C4305s, Continuation<? super C4305s>, Object> {

    /* JADX INFO: renamed from: a */
    public long f14250a;

    /* JADX INFO: renamed from: b */
    public int f14251b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ long f14252c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4232m1 f14253d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4226k1(C4232m1 c4232m1, Continuation<? super C4226k1> continuation) {
        super(2, continuation);
        this.f14253d = c4232m1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4226k1 c4226k1 = new C4226k1(this.f14253d, continuation);
        c4226k1.f14252c = ((C4305s) obj).f14596a;
        return c4226k1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C4305s c4305s, Continuation<? super C4305s> continuation) {
        long j10 = c4305s.f14596a;
        C4226k1 c4226k1 = new C4226k1(this.f14253d, continuation);
        c4226k1.f14252c = j10;
        return c4226k1.invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14251b;
        C4232m1 c4232m1 = this.f14253d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            j10 = this.f14252c;
            C18862b c18862b = c4232m1.f14273f;
            this.f14252c = j10;
            this.f14251b = 1;
            obj = c18862b.m25100b(j10, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            j10 = this.f14252c;
            C8541r.m11034b(obj);
        } else {
            if (i10 == 2) {
                j11 = this.f14250a;
                j10 = this.f14252c;
                C8541r.m11034b(obj);
                j12 = ((C4305s) obj).f14596a;
                C18862b c18862b2 = c4232m1.f14273f;
                long jM6528d = C4305s.m6528d(j11, j12);
                this.f14252c = j10;
                this.f14250a = j12;
                this.f14251b = 3;
                obj = c18862b2.m25099a(jM6528d, j12, this);
                if (obj != enumC18475a) {
                    j13 = j10;
                    j14 = j12;
                }
                return enumC18475a;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j14 = this.f14250a;
            j13 = this.f14252c;
            C8541r.m11034b(obj);
        }
        return new C4305s(C4305s.m6528d(j13, C4305s.m6528d(j14, ((C4305s) obj).f14596a)));
        long jM6528d2 = C4305s.m6528d(j10, ((C4305s) obj).f14596a);
        this.f14252c = j10;
        this.f14250a = jM6528d2;
        this.f14251b = 2;
        obj = c4232m1.m6386a(jM6528d2, this);
        if (obj != enumC18475a) {
            j11 = jM6528d2;
            j12 = ((C4305s) obj).f14596a;
            C18862b c18862b3 = c4232m1.f14273f;
            long jM6528d3 = C4305s.m6528d(j11, j12);
            this.f14252c = j10;
            this.f14250a = j12;
            this.f14251b = 3;
            obj = c18862b3.m25099a(jM6528d3, j12, this);
            if (obj != enumC18475a) {
                j13 = j10;
                j14 = j12;
                return new C4305s(C4305s.m6528d(j13, C4305s.m6528d(j14, ((C4305s) obj).f14596a)));
            }
        }
        return enumC18475a;
    }
}
