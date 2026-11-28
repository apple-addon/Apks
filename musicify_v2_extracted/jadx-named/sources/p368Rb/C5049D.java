package p368Rb;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.model.subscription.MusicEnumsKt;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000A.C0001b;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p324P9.C4597i;
import p347Qb.C4777a;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Rb.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.UtilsKt$rememberCanAddToLibrary$1$1", m24904f = "Utils.kt", m24905l = {C13449BR.useWidePointer}, m24906m = "invokeSuspend")
public final class C5049D extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f17184a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC9131C f17185b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f17186c;

    /* JADX INFO: renamed from: Rb.D$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.UtilsKt$rememberCanAddToLibrary$1$1$1", m24904f = "Utils.kt", m24905l = {463}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f17187a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f17188b;

        /* JADX INFO: renamed from: Rb.D$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26015a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC25623t0<Boolean> f17189a;

            public C26015a(InterfaceC25623t0<Boolean> interfaceC25623t0) {
                this.f17189a = interfaceC25623t0;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MusicStatus musicStatus;
                Object obj2 = ((C4589a) obj).f15517b;
                C4597i c4597i = obj2 instanceof C4597i ? (C4597i) obj2 : null;
                if (c4597i == null) {
                    return Unit.f64582a;
                }
                SubscriptionStatusMusic music = c4597i.f15548c.getMusic();
                if (music != null && (musicStatus = MusicEnumsKt.toMusicStatus(music)) != null) {
                    boolean z10 = musicStatus == MusicStatus.ENABLED && C0001b.m7g();
                    List<String> list = C5054I.f17205a;
                    this.f17189a.setValue(Boolean.valueOf(z10));
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f17188b = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f17188b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f17187a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                List<String> list = C5054I.f17205a;
                if (C0001b.m7g()) {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7054h()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z10);
                InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f17188b;
                interfaceC25623t0.setValue(boolValueOf);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15531j;
                C26015a c26015a = new C26015a(interfaceC25623t0);
                this.f17187a = 1;
                Object objCollect = c4873k0.f16331a.collect(new C5050E(c26015a), this);
                if (objCollect != enumC18475a) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5049D(InterfaceC9131C interfaceC9131C, InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super C5049D> continuation) {
        super(2, continuation);
        this.f17185b = interfaceC9131C;
        this.f17186c = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5049D(this.f17185b, this.f17186c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C5049D) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f17184a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
            a aVar = new a(this.f17186c, null);
            this.f17184a = 1;
            if (C9146P.m12787b(this.f17185b, bVar, aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
