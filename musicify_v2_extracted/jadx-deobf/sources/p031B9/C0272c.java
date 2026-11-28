package p031B9;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.DeveloperToken;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p067D1.C0767v;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p326Pb.C4603e;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;
import p994zb.C25777e;

/* JADX INFO: renamed from: B9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getDeveloperToken$2", m24904f = "MediaApiTokenProviderImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C0272c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f949a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0277h f950b;

    /* JADX INFO: renamed from: B9.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getDeveloperToken$2$newDevTokenResponse$1", m24904f = "MediaApiTokenProviderImpl.kt", m24905l = {91}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super DeveloperToken>, Object> {

        /* JADX INFO: renamed from: a */
        public int f951a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C0277h f952b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0277h c0277h, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f952b = c0277h;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f952b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super DeveloperToken> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f951a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            String str = this.f952b.f963b;
            C0767v.m1394e();
            this.f951a = 1;
            Object objM6901b = C4603e.m6901b(new C25777e(1, null), this);
            return objM6901b == enumC18475a ? enumC18475a : objM6901b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0272c(C0277h c0277h, Continuation<? super C0272c> continuation) {
        super(2, continuation);
        this.f950b = c0277h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C0272c c0272c = new C0272c(this.f950b, continuation);
        c0272c.f949a = obj;
        return c0272c;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C0272c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.lang.String] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        ?? token;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C0277h c0277h = this.f950b;
        String str = c0277h.f963b;
        C19964F c19964f = new C19964F();
        ?? Mo27155i = c0277h.f962a.mo27155i("musicAndroid");
        c19964f.f64587a = Mo27155i;
        if (Mo27155i != 0 && Mo27155i.length() != 0) {
            Objects.toString(c19964f.f64587a);
            return c19964f.f64587a;
        }
        try {
            DeveloperToken developerToken = (DeveloperToken) C4101g.m6222d(C18311f.f58862a, new a(c0277h, null));
            if (developerToken == null || (token = developerToken.getToken()) == 0) {
                return c19964f.f64587a;
            }
            c19964f.f64587a = token;
            T t9 = c19964f.f64587a;
            if (t9 == 0) {
                return null;
            }
            Objects.toString(t9);
            String str2 = (String) c19964f.f64587a;
            if (str2 != null) {
                c0277h.f962a.mo27148b("musicAndroid", str2);
            }
            return c19964f.f64587a;
        } catch (Exception e10) {
            e10.getMessage();
            e10.printStackTrace();
        }
    }
}
