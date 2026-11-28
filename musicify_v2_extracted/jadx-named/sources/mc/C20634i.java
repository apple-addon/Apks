package mc;

import ai.C8541r;
import android.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: mc.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.BaseListWidgetRepository$refreshDataSource$1", m24904f = "BaseListWidgetRepository.kt", m24905l = {93, 96}, m24906m = "invokeSuspend")
public final class C20634i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public List f67025a;

    /* JADX INFO: renamed from: b */
    public int[] f67026b;

    /* JADX INFO: renamed from: c */
    public AbstractC20638m f67027c;

    /* JADX INFO: renamed from: d */
    public int f67028d;

    /* JADX INFO: renamed from: e */
    public int f67029e;

    /* JADX INFO: renamed from: f */
    public int f67030f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC20638m f67031g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f67032h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int[] f67033j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20634i(AbstractC20638m abstractC20638m, boolean z10, int[] iArr, Continuation<? super C20634i> continuation) {
        super(2, continuation);
        this.f67031g = abstractC20638m;
        this.f67032h = z10;
        this.f67033j = iArr;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20634i(this.f67031g, this.f67032h, this.f67033j, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20634i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[Catch: Exception -> 0x001e, CancellationException -> 0x008b, TryCatch #2 {CancellationException -> 0x008b, Exception -> 0x001e, blocks: (B:7:0x001a, B:29:0x006b, B:26:0x0053, B:13:0x0028, B:19:0x003a, B:21:0x0041, B:24:0x0048, B:30:0x006d, B:16:0x002f), top: B:37:0x0008 }] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (r6.m27205h(r11, r10, r8) == r0) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0068 -> B:29:0x006b). Please report as a decompilation issue!!! */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List list;
        int[] iArr;
        int length;
        int i10;
        AbstractC20638m abstractC20638m;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f67030f;
        AbstractC20638m abstractC20638m2 = this.f67031g;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                boolean z10 = this.f67032h;
                this.f67030f = 1;
                obj = abstractC20638m2.mo27204f(z10, this);
                if (obj == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                length = this.f67029e;
                i10 = this.f67028d;
                abstractC20638m = this.f67027c;
                iArr = this.f67026b;
                list = this.f67025a;
                C8541r.m11034b(obj);
            }
            i10++;
            if (i10 < length) {
                int i12 = iArr[i10];
                this.f67025a = list;
                this.f67026b = iArr;
                this.f67027c = abstractC20638m;
                this.f67028d = i10;
                this.f67029e = length;
                this.f67030f = 2;
            }
            return Unit.f64582a;
            List list2 = (List) obj;
            List list3 = list2;
            if (list3 == null || list3.isEmpty()) {
                C4060K.m6151c(Log.w(abstractC20638m2.mo27202d(), "refresh() queryDataSource returned empty/null"));
            } else {
                int[] iArr2 = this.f67033j;
                list = list2;
                iArr = iArr2;
                length = iArr2.length;
                i10 = 0;
                abstractC20638m = abstractC20638m2;
                if (i10 < length) {
                    int i13 = iArr[i10];
                    this.f67025a = list;
                    this.f67026b = iArr;
                    this.f67027c = abstractC20638m;
                    this.f67028d = i10;
                    this.f67029e = length;
                    this.f67030f = 2;
                }
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            C4060K.m6151c(Log.e(abstractC20638m2.mo27202d(), "refreshDataSource failed for widget", e11));
        }
        return Unit.f64582a;
    }
}
