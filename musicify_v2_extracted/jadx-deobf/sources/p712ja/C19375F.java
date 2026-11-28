package p712ja;

import ai.C8541r;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.DownloadPreferencesManager$setDownloadLocationVerifiedBlocking$1", m24904f = "DownloadPreferencesManager.kt", m24905l = {C13449BR.showBottomMargin, C13449BR.showButton, 382, 383}, m24906m = "invokeSuspend")
public final class C19375F extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62035a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f62036b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EnumC12368g f62037c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19375F(String str, EnumC12368g enumC12368g, Continuation<? super C19375F> continuation) {
        super(2, continuation);
        this.f62036b = str;
        this.f62037c = enumC12368g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19375F(this.f62036b, this.f62037c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
        return ((C19375F) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[PHI: r9
      0x0061: PHI (r9v8 java.lang.Object) = (r9v7 java.lang.Object), (r9v0 java.lang.Object) binds: [B:21:0x005e, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        if (r9 == r0) goto L27;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62035a;
        String str = this.f62036b;
        EnumC12368g enumC12368g = this.f62037c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19383J c19383j = C19383J.f62054a;
            this.f62035a = 1;
            c19383j.getClass();
            if (C19383J.m25693i(str, this) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 == 2) {
                C8541r.m11034b(obj);
                C19383J.f62054a.getClass();
                C19374E0 c19374e0M25691g = C19383J.m25691g();
                AbstractC4310e.a<String> aVar = C19383J.f62055b;
                this.f62035a = 3;
                obj = c19374e0M25691g.m25681f(aVar, this);
                if (obj != enumC18475a) {
                    if (C19981l.m26521c(obj, str)) {
                        C19383J.f62054a.getClass();
                        C19374E0 c19374e0M25690f = C19383J.m25690f();
                        AbstractC4310e.a<String> aVar2 = C19383J.f62064k;
                        this.f62035a = 4;
                        obj = c19374e0M25690f.m25681f(aVar2, this);
                    }
                    return Boolean.valueOf(z);
                }
                return enumC18475a;
            }
            if (i10 == 3) {
                C8541r.m11034b(obj);
                if (C19981l.m26521c(obj, str)) {
                    C19383J.f62054a.getClass();
                    C19374E0 c19374e0M25690f2 = C19383J.m25690f();
                    AbstractC4310e.a<String> aVar3 = C19383J.f62064k;
                    this.f62035a = 4;
                    obj = c19374e0M25690f2.m25681f(aVar3, this);
                }
                return Boolean.valueOf(z);
            }
            if (i10 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        boolean z10 = C19981l.m26521c(obj, enumC12368g.name());
        return Boolean.valueOf(z10);
        C19383J c19383j2 = C19383J.f62054a;
        this.f62035a = 2;
        c19383j2.getClass();
        if (C19383J.m25694j(enumC12368g, this) != enumC18475a) {
            C19383J.f62054a.getClass();
            C19374E0 c19374e0M25691g2 = C19383J.m25691g();
            AbstractC4310e.a<String> aVar4 = C19383J.f62055b;
            this.f62035a = 3;
            obj = c19374e0M25691g2.m25681f(aVar4, this);
            if (obj != enumC18475a) {
                if (C19981l.m26521c(obj, str)) {
                    C19383J.f62054a.getClass();
                    C19374E0 c19374e0M25690f3 = C19383J.m25690f();
                    AbstractC4310e.a<String> aVar5 = C19383J.f62064k;
                    this.f62035a = 4;
                    obj = c19374e0M25690f3.m25681f(aVar5, this);
                }
                return Boolean.valueOf(z10);
            }
        }
        return enumC18475a;
    }
}
