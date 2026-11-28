package p095E7;

import ai.C8541r;
import androidx.paging.C9284F;
import androidx.paging.C9302W;
import androidx.paging.C9323i0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p355Qj.InterfaceC4866h;
import p402T4.C6312c0;
import p402T4.C6316e0;
import p402T4.C6330l0;
import p402T4.C6332m0;
import p402T4.EnumC6356y0;

/* JADX INFO: renamed from: E7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1014k<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h f3233a;

    /* JADX INFO: renamed from: E7.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$$inlined$map$1$2", m24904f = "CollectionTrackListHelper.kt", m24905l = {50}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f3234a;

        /* JADX INFO: renamed from: b */
        public int f3235b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f3234a = obj;
            this.f3235b |= Integer.MIN_VALUE;
            return C1014k.this.emit(null, this);
        }
    }

    public C1014k(InterfaceC4866h interfaceC4866h) {
        this.f3233a = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f3235b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f3235b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f3234a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f3235b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            C9302W c9302w = (C9302W) obj;
            C1017n c1017n = new C1017n(2, null);
            C19981l.m26525g(c9302w, "<this>");
            C6316e0 c6316e0 = new C6316e0(c9302w.f33134a, c1017n);
            C9284F.c uiReceiver = c9302w.f33135b;
            C19981l.m26525g(uiReceiver, "uiReceiver");
            C9284F.b hintReceiver = c9302w.f33136c;
            C19981l.m26525g(hintReceiver, "hintReceiver");
            C6312c0 cachedPageEvent = C6312c0.f21212a;
            C19981l.m26525g(cachedPageEvent, "cachedPageEvent");
            C1018o c1018o = new C1018o(3, null);
            EnumC6356y0 terminalSeparatorType = EnumC6356y0.FULLY_COMPLETE;
            C19981l.m26525g(terminalSeparatorType, "terminalSeparatorType");
            C9302W c9302w2 = new C9302W(new C6330l0(c6316e0, new C9323i0(terminalSeparatorType, new C6332m0(c1018o, null))), uiReceiver, hintReceiver, cachedPageEvent);
            aVar.f3235b = 1;
            if (this.f3233a.emit(c9302w2, aVar) == enumC18475a) {
                return enumC18475a;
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
