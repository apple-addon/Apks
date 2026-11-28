package p215K2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.nrPlayShareParticipants, C13449BR.numberSongs}, m24906m = "invokeSuspend")
public final class C3150x extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Pair<? extends AbstractC3130k0<Object>, ? extends Boolean>>, Object> {

    /* JADX INFO: renamed from: a */
    public Throwable f10232a;

    /* JADX INFO: renamed from: b */
    public int f10233b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ boolean f10234c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3133m<Object> f10235d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f10236e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3150x(C3133m<Object> c3133m, int i10, Continuation<? super C3150x> continuation) {
        super(2, continuation);
        this.f10235d = c3133m;
        this.f10236e = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3150x c3150x = new C3150x(this.f10235d, this.f10236e, continuation);
        c3150x.f10234c = ((Boolean) obj).booleanValue();
        return c3150x;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Boolean bool, Continuation<? super Pair<? extends AbstractC3130k0<Object>, ? extends Boolean>> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C3150x) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        Throwable th2;
        boolean z10;
        AbstractC3130k0 c3110a0;
        ?? r10;
        ?? r11;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r12 = this.f10233b;
        C3133m<Object> c3133m = this.f10235d;
        try {
            if (r12 == 0) {
                C8541r.m11034b(obj);
                boolean z11 = this.f10234c;
                this.f10234c = z11;
                this.f10233b = 1;
                obj = C3133m.m4925f(c3133m, z11, this);
                r12 = z11;
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (r12 != 1) {
                    if (r12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = this.f10234c;
                    th2 = this.f10232a;
                    C8541r.m11034b(obj);
                    iIntValue = ((Number) obj).intValue();
                    r11 = z10;
                    c3110a0 = new C3110a0(iIntValue, th2);
                    r10 = r11;
                    return new Pair(c3110a0, Boolean.valueOf((boolean) r10));
                }
                boolean z12 = this.f10234c;
                C8541r.m11034b(obj);
                r12 = z12;
            }
            c3110a0 = (AbstractC3130k0) obj;
            r10 = r12;
        } catch (Throwable th3) {
            if (r12 != 0) {
                InterfaceC3107Y interfaceC3107YM4926g = c3133m.m4926g();
                this.f10232a = th3;
                this.f10234c = r12;
                this.f10233b = 2;
                Integer version = interfaceC3107YM4926g.getVersion();
                if (version != enumC18475a) {
                    obj = version;
                    th2 = th3;
                    z10 = r12 == true ? 1 : 0;
                }
                return enumC18475a;
            }
            iIntValue = this.f10236e;
            th2 = th3;
            r11 = r12;
        }
        return new Pair(c3110a0, Boolean.valueOf((boolean) r10));
    }
}
