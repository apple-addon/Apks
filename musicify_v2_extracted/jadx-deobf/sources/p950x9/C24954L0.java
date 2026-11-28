package p950x9;

import ai.C8541r;
import com.apple.android.music.library3.librarypin.C13018p;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import p035Bd.C0354c;
import p149Gj.C1711b;
import p292Nj.InterfaceC4052G;
import p721jk.AbstractC19577F;
import p721jk.C19575D;
import p803oi.InterfaceC21237p;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: x9.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", m24904f = "MediaApiOkHttpUtils.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C24954L0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19575D f85026a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f85027b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Integer f85028c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24954L0(C19575D c19575d, String str, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f85026a = c19575d;
        this.f85027b = str;
        this.f85028c = num;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24954L0(this.f85026a, this.f85027b, this.f85028c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C24954L0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IOException, InvocationTargetException {
        AbstractC19577F abstractC19577F;
        AbstractC19577F abstractC19577F2;
        AbstractC19577F abstractC19577F3;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C19575D c19575d = this.f85026a;
        InputStream inputStreamM25980a = (c19575d == null || (abstractC19577F3 = c19575d.f62888g) == null) ? null : abstractC19577F3.m25980a();
        C25009d1.f85258a.getClass();
        InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(String.class);
        if (c19575d != null && (abstractC19577F2 = c19575d.f62888g) != null) {
            new Long(abstractC19577F2.mo392b());
        }
        Objects.toString(interfaceC23815dMo26494b);
        Objects.toString(inputStreamM25980a);
        if (inputStreamM25980a != null && ((abstractC19577F = c19575d.f62888g) == null || abstractC19577F.mo392b() != 0)) {
            try {
                String strM16751n = C13018p.m16751n(new BufferedReader(new InputStreamReader(inputStreamM25980a, C1711b.f5563b), C16311C.ROLE_FLAG_EASY_TO_READ));
                inputStreamM25980a.close();
                return strM16751n;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0354c.m563g(inputStreamM25980a, th2);
                    throw th3;
                }
            }
        }
        Object objNewInstance = String.class.getConstructor(new Class[0]).newInstance(new Object[0]);
        if (!(objNewInstance instanceof MediaApiResponse)) {
            Objects.toString(objNewInstance);
            return objNewInstance;
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objNewInstance;
        Integer num = this.f85028c;
        if (num == null) {
            num = new Integer(0);
        }
        mediaApiResponse.setHttpStatusCode(num);
        return objNewInstance;
    }
}
