package p950x9;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import p035Bd.C0354c;
import p104Eg.C1097b;
import p122Fd.C1417d;
import p128Fj.C1471t;
import p292Nj.InterfaceC4052G;
import p660gk.C18823r;
import p660gk.EnumC18807b;
import p721jk.AbstractC19577F;
import p721jk.C19575D;
import p803oi.InterfaceC21237p;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: x9.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", m24904f = "MediaApiOkHttpUtils.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C25050r0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaApiPlayAssetsResponse>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19575D f85426a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f85427b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Integer f85428c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25050r0(C19575D c19575d, String str, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f85426a = c19575d;
        this.f85427b = str;
        this.f85428c = num;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25050r0(this.f85426a, this.f85427b, this.f85428c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaApiPlayAssetsResponse> continuation) {
        return ((C25050r0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IOException, InvocationTargetException {
        AbstractC19577F abstractC19577F;
        AbstractC19577F abstractC19577F2;
        AbstractC19577F abstractC19577F3;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C19575D c19575d = this.f85426a;
        InputStream inputStreamM25980a = (c19575d == null || (abstractC19577F3 = c19575d.f62888g) == null) ? null : abstractC19577F3.m25980a();
        C25009d1.f85258a.getClass();
        C19966H c19966h = C19965G.f64588a;
        InterfaceC23815d interfaceC23815dMo26494b = c19966h.mo26494b(MediaApiPlayAssetsResponse.class);
        if (c19575d != null && (abstractC19577F2 = c19575d.f62888g) != null) {
            new Long(abstractC19577F2.mo392b());
        }
        Objects.toString(interfaceC23815dMo26494b);
        Objects.toString(inputStreamM25980a);
        if (inputStreamM25980a != null && ((abstractC19577F = c19575d.f62888g) == null || abstractC19577F.mo392b() != 0)) {
            try {
                C18823r c18823r = C25009d1.a.f85259a;
                Object objM2512D = C1471t.m2512D(C1417d.m2441f(c18823r, inputStreamM25980a, C1097b.m1804d(c18823r.f60461b, c19966h.mo26494b(MediaApiPlayAssetsResponse.class)), EnumC18807b.AUTO_DETECT));
                inputStreamM25980a.close();
                return objM2512D;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0354c.m563g(inputStreamM25980a, th2);
                    throw th3;
                }
            }
        }
        Object objNewInstance = MediaApiPlayAssetsResponse.class.getConstructor(new Class[0]).newInstance(new Object[0]);
        if (!(objNewInstance instanceof MediaApiResponse)) {
            Objects.toString(objNewInstance);
            return objNewInstance;
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objNewInstance;
        Integer num = this.f85428c;
        if (num == null) {
            num = new Integer(0);
        }
        mediaApiResponse.setHttpStatusCode(num);
        return objNewInstance;
    }
}
