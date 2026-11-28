package p322P7;

import ai.C8541r;
import com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p778n9.C20770d;
import p794o9.EnumC21144g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: P7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker$executeAudioAnalysisDownloadedTracksSanitizer$1", m24904f = "AudioAnalysisSanitizerWorker.kt", m24905l = {46, 58}, m24906m = "invokeSuspend")
public final class C4585b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15502a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AudioAnalysisSanitizerWorker f15503b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4585b(AudioAnalysisSanitizerWorker audioAnalysisSanitizerWorker, Continuation<? super C4585b> continuation) {
        super(2, continuation);
        this.f15503b = audioAnalysisSanitizerWorker;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4585b(this.f15503b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4585b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        if (r3.m27364b(r1, r7, false, r6) == r0) goto L26;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15502a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f15502a = 1;
            obj = AudioAnalysisSanitizerWorker.m16005g(this.f15503b, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        ArrayList<String> arrayList = (ArrayList) obj;
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        if (C20770d.f67450d == null) {
            C20770d.f67450d = new C20770d();
        }
        C20770d c20770d = C20770d.f67450d;
        C19981l.m26522d(c20770d);
        for (String str : arrayList) {
            if (C20770d.m27363e(str) == null) {
                arrayList2.add(str);
            }
        }
        if (!arrayList2.isEmpty()) {
            EnumC21144g enumC21144g = EnumC21144g.DOWNLOAD;
            this.f15502a = 2;
        }
        return Unit.f64582a;
    }
}
