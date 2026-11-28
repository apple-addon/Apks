package com.apple.android.music.commerce.billing.network;

import ai.C8541r;
import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import p035Bd.C0354c;
import p122Fd.C1417d;
import p128Fj.C1471t;
import p292Nj.InterfaceC4052G;
import p660gk.C18823r;
import p660gk.EnumC18807b;
import p721jk.AbstractC19577F;
import p721jk.C19575D;
import p803oi.InterfaceC21237p;
import p950x9.C25009d1;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n"}, m26487d2 = {"T", "LNj/G;", "kotlin.jvm.PlatformType", "<anonymous>"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", m24904f = "MediaApiOkHttpUtils.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C11282x50d8582e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super ITunesAuthBaseResponse>, Object> {
    final /* synthetic */ String $identifier;
    final /* synthetic */ C19575D $response;
    final /* synthetic */ Integer $statusCode;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11282x50d8582e(C19575D c19575d, String str, Integer num, Continuation continuation) {
        super(2, continuation);
        this.$response = c19575d;
        this.$identifier = str;
        this.$statusCode = num;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11282x50d8582e(this.$response, this.$identifier, this.$statusCode, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super ITunesAuthBaseResponse> continuation) {
        return ((C11282x50d8582e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IOException, InvocationTargetException {
        AbstractC19577F abstractC19577F;
        AbstractC19577F abstractC19577F2;
        AbstractC19577F abstractC19577F3;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        C19575D c19575d = this.$response;
        InputStream inputStreamM25980a = (c19575d == null || (abstractC19577F3 = c19575d.f62888g) == null) ? null : abstractC19577F3.m25980a();
        C25009d1.f85258a.getClass();
        InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(ITunesAuthBaseResponse.class);
        C19575D c19575d2 = this.$response;
        if (c19575d2 != null && (abstractC19577F2 = c19575d2.f62888g) != null) {
            new Long(abstractC19577F2.mo392b());
        }
        Objects.toString(interfaceC23815dMo26494b);
        Objects.toString(inputStreamM25980a);
        if (inputStreamM25980a == null || ((abstractC19577F = this.$response.f62888g) != null && abstractC19577F.mo392b() == 0)) {
            Object objNewInstance = ITunesAuthBaseResponse.class.getConstructor(new Class[0]).newInstance(new Object[0]);
            Integer num = this.$statusCode;
            if (!(objNewInstance instanceof MediaApiResponse)) {
                Objects.toString(objNewInstance);
                return objNewInstance;
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objNewInstance;
            if (num == null) {
                num = new Integer(0);
            }
            mediaApiResponse.setHttpStatusCode(num);
            return objNewInstance;
        }
        try {
            C18823r c18823r = C25009d1.a.f85259a;
            EnumC18807b enumC18807b = EnumC18807b.AUTO_DETECT;
            c18823r.getClass();
            Object objM2512D = C1471t.m2512D(C1417d.m2441f(c18823r, inputStreamM25980a, ITunesAuthBaseResponse.INSTANCE.serializer(), enumC18807b));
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
}
