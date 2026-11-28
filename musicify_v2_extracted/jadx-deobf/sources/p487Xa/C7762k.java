package p487Xa;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.model.SocialProfileStatus;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p083Dh.InterfaceC0872d;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p270Mh.C3747a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Xa.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7762k<T> implements InterfaceC25930p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18781i f26487a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f26488b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f26489c;

    /* JADX INFO: renamed from: Xa.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileActions$mutate$$inlined$singleFromCoroutine$1$1", m24904f = "SocialProfileActions.kt", m24905l = {41, 49}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f26490a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3747a.a f26491b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f26492c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f26493d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f26494e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C3747a.a aVar, Continuation continuation, InterfaceC21237p interfaceC21237p, String str, String str2) {
            super(2, continuation);
            this.f26491b = aVar;
            this.f26492c = (AbstractC18781i) interfaceC21237p;
            this.f26493d = str;
            this.f26494e = str2;
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26491b, continuation, this.f26492c, this.f26493d, this.f26494e);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
        
            if (r6 == r1) goto L21;
         */
        /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.p] */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f26490a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    ?? r10 = this.f26492c;
                    this.f26490a = 1;
                    obj = r10.invoke(mediaApi, this);
                    if (obj == enumC18475a) {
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
                SocialProfileStatus socialProfileStatus = (SocialProfileStatus) obj;
                C19981l.m26525g(C7767p.f26509a, "<this>");
                if (!this.f26491b.mo318e()) {
                    this.f26491b.m5758a(socialProfileStatus);
                }
                return Unit.f64582a;
                if (obj == null) {
                    C0514b.m950i(C7767p.f26509a, new C7763l(this.f26493d, 0, this.f26494e));
                    throw new IllegalStateException("Social " + this.f26493d + " was rejected for " + this.f26494e);
                }
                C7768q.f26510a.getClass();
                C7768q.f26516g = true;
                C7767p c7767p = C7767p.f26509a;
                String str = this.f26494e;
                this.f26490a = 2;
                obj = c7767p.m10243a(str, this);
            } catch (CancellationException unused) {
            } catch (Exception e10) {
                if (!this.f26491b.mo318e()) {
                    this.f26491b.m5760c(e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Xa.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0872d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4059J0 f26495a;

        public b(C4059J0 c4059j0) {
            this.f26495a = c4059j0;
        }

        @Override // p083Dh.InterfaceC0872d
        public final void cancel() {
            this.f26495a.mo6132a(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7762k(InterfaceC21237p interfaceC21237p, String str, String str2) {
        this.f26487a = (AbstractC18781i) interfaceC21237p;
        this.f26488b = str;
        this.f26489c = str2;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [gi.i, oi.p] */
    @Override // p1000zh.InterfaceC25930p
    public final void subscribe(InterfaceC25928n<T> interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C3747a.a aVar = (C3747a.a) interfaceC25928n;
        aVar.m5759b(new b(C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new a(aVar, null, this.f26487a, this.f26488b, this.f26489c), 3)));
    }
}
