package p368Rb;

import ai.C8541r;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p324P9.C4589a;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: Rb.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5050E<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h f17190a;

    /* JADX INFO: renamed from: Rb.E$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.UtilsKt$rememberCanAddToLibrary$1$1$1$invokeSuspend$$inlined$filter$1$2", m24904f = "Utils.kt", m24905l = {50}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f17191a;

        /* JADX INFO: renamed from: b */
        public int f17192b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f17191a = obj;
            this.f17192b |= Integer.MIN_VALUE;
            return C5050E.this.emit(null, this);
        }
    }

    public C5050E(InterfaceC4866h interfaceC4866h) {
        this.f17190a = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f17192b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f17192b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f17191a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f17192b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            if (((C4589a) obj).f15516a == EnumC15618e.SUBSCRIPTION_STATUS_CHANGED) {
                aVar.f17192b = 1;
                if (this.f17190a.emit(obj, aVar) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj2);
        }
        return Unit.f64582a;
    }
}
