package p322P7;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p778n9.C20770d;
import p794o9.C21141d;
import p794o9.EnumC21144g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: P7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.audioanalysis.AudioAnalysisRefreshWorker$executeAudioAnalysisRefreshTracksSanitizer$1", m24904f = "AudioAnalysisRefreshWorker.kt", m24905l = {42}, m24906m = "invokeSuspend")
public final class C4584a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15501a;

    public C4584a() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4584a(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4584a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15501a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            if (C20770d.f67450d == null) {
                C20770d.f67450d = new C20770d();
            }
            C19981l.m26522d(C20770d.f67450d);
            List<String> listMo27853b = C21141d.m27856a().mo16861b().mo27853b();
            listMo27853b.size();
            if (C20770d.f67450d == null) {
                C20770d.f67450d = new C20770d();
            }
            C20770d c20770d = C20770d.f67450d;
            C19981l.m26522d(c20770d);
            if (!listMo27853b.isEmpty()) {
                EnumC21144g enumC21144g = EnumC21144g.DOWNLOAD;
                this.f15501a = 1;
                if (c20770d.m27364b(listMo27853b, enumC21144g, true, this) == enumC18475a) {
                    return enumC18475a;
                }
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
