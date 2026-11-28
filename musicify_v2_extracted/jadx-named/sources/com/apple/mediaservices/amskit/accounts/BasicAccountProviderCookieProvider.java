package com.apple.mediaservices.amskit.accounts;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.bindings.Expected;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p537Zj.InterfaceC8346a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0097@¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0097@¢\u0006\u0004\b\u001a\u0010\u0011J\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00160\u0013H\u0097@¢\u0006\u0004\b\u001b\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001e¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "LZj/a;", "mutex", "Lai/z;", "Lcom/apple/mediaservices/amskit/accounts/DSID;", "accountDSID", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "storage", "<init>", "(LZj/a;JLcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;Lkotlin/jvm/internal/g;)V", "Lcom/apple/mediaservices/amskit/accounts/Cookie;", "", "makeKey", "(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Ljava/lang/String;", "", "removeExpiredCookies", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "httpCookie", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "addCookie", "(Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", AccountProperties.Cookies, "addCookies", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "getCookies", "LZj/a;", "J", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class BasicAccountProviderCookieProvider implements ICookieProvider {
    private final long accountDSID;
    private final InterfaceC8346a mutex;
    private final IBasicAccountProviderStorage storage;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookie$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text, 337, 338}, m24906m = "addCookie")
    public static final class C157531 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C157531(Continuation<? super C157531> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProviderCookieProvider.this.addCookie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$addCookies$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text, C13449BR.querySummarizationLink, C13449BR.querySummarizationTitle}, m24906m = "addCookies")
    public static final class C157541 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C157541(Continuation<? super C157541> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProviderCookieProvider.this.addCookies(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$clear$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text, 356}, m24906m = "clear")
    public static final class C157551 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C157551(Continuation<? super C157551> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProviderCookieProvider.this.clear(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$getCookies$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text, C13449BR.rootPaddingTop, C13449BR.rtlMirror}, m24906m = "getCookies")
    public static final class C157561 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C157561(Continuation<? super C157561> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProviderCookieProvider.this.getCookies(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider$removeExpiredCookies$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.secondarySubTitle, C13449BR.seekBarChangeListener}, m24906m = "removeExpiredCookies")
    public static final class C157571 extends AbstractC18775c {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C157571(Continuation<? super C157571> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProviderCookieProvider.this.removeExpiredCookies(this);
        }
    }

    public /* synthetic */ BasicAccountProviderCookieProvider(InterfaceC8346a interfaceC8346a, long j10, IBasicAccountProviderStorage iBasicAccountProviderStorage, C19976g c19976g) {
        this(interfaceC8346a, j10, iBasicAccountProviderStorage);
    }

    private final String makeKey(Cookie cookie) {
        return cookie.getDomain() + '|' + cookie.getName() + '|' + cookie.getPath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object removeExpiredCookies(Continuation<? super Unit> continuation) {
        C157571 c157571;
        long j10;
        Iterator it;
        Long expirationTimePoint;
        if (continuation instanceof C157571) {
            c157571 = (C157571) continuation;
            int i10 = c157571.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157571.label = i10 - Integer.MIN_VALUE;
            } else {
                c157571 = new C157571(continuation);
            }
        } else {
            c157571 = new C157571(continuation);
        }
        Object objMo32505getCookieForAccount4PLdz1A = c157571.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157571.label;
        if (i11 == 0) {
            C8541r.m11034b(objMo32505getCookieForAccount4PLdz1A);
            int i12 = C2035a.f6615d;
            long jM3379t = C2035a.m3379t(C1710a.m2908v(new Date().getTime(), EnumC2037c.MILLISECONDS), EnumC2037c.SECONDS);
            IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
            long j11 = this.accountDSID;
            c157571.J$0 = jM3379t;
            c157571.label = 1;
            objMo32505getCookieForAccount4PLdz1A = iBasicAccountProviderStorage.mo32505getCookieForAccount4PLdz1A(j11, c157571);
            if (objMo32505getCookieForAccount4PLdz1A != enumC18475a) {
                j10 = jM3379t;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            j10 = c157571.J$0;
            C8541r.m11034b(objMo32505getCookieForAccount4PLdz1A);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c157571.J$0;
            it = (Iterator) c157571.L$0;
            C8541r.m11034b(objMo32505getCookieForAccount4PLdz1A);
        }
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            expirationTimePoint = cookie.getExpirationTimePoint();
            if (expirationTimePoint == null && expirationTimePoint.longValue() <= j10) {
                IBasicAccountProviderStorage iBasicAccountProviderStorage2 = this.storage;
                long j12 = this.accountDSID;
                String strMakeKey = makeKey(cookie);
                c157571.L$0 = it;
                c157571.J$0 = j10;
                c157571.label = 2;
                if (iBasicAccountProviderStorage2.mo32507removeCookieForAccountE0BElUM(j12, strMakeKey, c157571) == enumC18475a) {
                    return enumC18475a;
                }
            }
        }
        return Unit.f64582a;
        it = ((List) objMo32505getCookieForAccount4PLdz1A).iterator();
        while (it.hasNext()) {
            Cookie cookie2 = (Cookie) it.next();
            expirationTimePoint = cookie2.getExpirationTimePoint();
            if (expirationTimePoint == null) {
            }
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider] */
    /* JADX WARN: Type inference failed for: r10v10, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.apple.mediaservices.amskit.accounts.Cookie, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.apple.mediaservices.amskit.accounts.Cookie] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public Object addCookie(Cookie cookie, Continuation<? super Expected<Unit>> continuation) throws Throwable {
        C157531 c157531;
        Throwable th2;
        ?? r10;
        ?? r11;
        InterfaceC8346a interfaceC8346a;
        ?? r12;
        if (continuation instanceof C157531) {
            c157531 = (C157531) continuation;
            int i10 = c157531.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157531.label = i10 - Integer.MIN_VALUE;
            } else {
                c157531 = new C157531(continuation);
            }
        } else {
            c157531 = new C157531(continuation);
        }
        C157531 c157532 = c157531;
        Object obj = c157532.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157532.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                InterfaceC8346a interfaceC8346a2 = this.mutex;
                c157532.L$0 = cookie;
                c157532.L$1 = interfaceC8346a2;
                c157532.label = 1;
                if (interfaceC8346a2.mo10873a(c157532) != enumC18475a) {
                    r11 = cookie;
                    interfaceC8346a = interfaceC8346a2;
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c157532.L$0;
                    C8541r.m11034b(obj);
                    cookie = interfaceC8346a3;
                    c157532.L$0 = cookie;
                    c157532.label = 3;
                    if (removeExpiredCookies(c157532) != enumC18475a) {
                        r12 = cookie;
                        Expected expectedSuccess = Expected.INSTANCE.success(Unit.f64582a);
                        r12.mo10874b(null);
                        return expectedSuccess;
                    }
                    return enumC18475a;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r12 = (InterfaceC8346a) c157532.L$0;
                try {
                    C8541r.m11034b(obj);
                    r12 = r12;
                    Expected expectedSuccess2 = Expected.INSTANCE.success(Unit.f64582a);
                    r12.mo10874b(null);
                    return expectedSuccess2;
                } catch (Throwable th3) {
                    th2 = th3;
                    r10 = r12;
                    r10.mo10874b(null);
                    throw th2;
                }
            }
            InterfaceC8346a interfaceC8346a4 = (InterfaceC8346a) c157532.L$1;
            Cookie cookie2 = (Cookie) c157532.L$0;
            C8541r.m11034b(obj);
            r11 = cookie2;
            interfaceC8346a = interfaceC8346a4;
            ?? r13 = this.storage;
            long j10 = this.accountDSID;
            String strMakeKey = makeKey(r11);
            c157532.L$0 = interfaceC8346a;
            c157532.L$1 = null;
            c157532.label = 2;
            cookie = interfaceC8346a;
            if (r13.mo32504addCookieForAccountv3sQxsQ(j10, strMakeKey, r11, c157532) != enumC18475a) {
                c157532.L$0 = cookie;
                c157532.label = 3;
                if (removeExpiredCookies(c157532) != enumC18475a) {
                    r12 = cookie;
                    Expected expectedSuccess3 = Expected.INSTANCE.success(Unit.f64582a);
                    r12.mo10874b(null);
                    return expectedSuccess3;
                }
            }
            return enumC18475a;
        } catch (Throwable th4) {
            ?? r14 = cookie;
            th2 = th4;
            r10 = r14;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c A[Catch: all -> 0x0098, TryCatch #1 {all -> 0x0098, blocks: (B:31:0x0076, B:33:0x007c, B:38:0x009c), top: B:53:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:0: B:53:0x0076->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        if (r12.mo10873a(r6) == r0) goto L40;
     */
    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object addCookies(List<Cookie> list, Continuation<? super Expected<Unit>> continuation) throws Throwable {
        C157541 c157541;
        InterfaceC8346a interfaceC8346a;
        Throwable th2;
        Iterator<Cookie> it;
        Throwable th3;
        InterfaceC8346a interfaceC8346a2;
        Cookie next;
        IBasicAccountProviderStorage iBasicAccountProviderStorage;
        long j10;
        String strMakeKey;
        if (continuation instanceof C157541) {
            c157541 = (C157541) continuation;
            int i10 = c157541.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157541.label = i10 - Integer.MIN_VALUE;
            } else {
                c157541 = new C157541(continuation);
            }
        } else {
            c157541 = new C157541(continuation);
        }
        C157541 c157542 = c157541;
        Object obj = c157542.result;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157542.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC8346a = this.mutex;
                c157542.L$0 = list;
                c157542.L$1 = interfaceC8346a;
                c157542.label = 1;
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC8346a2 = (InterfaceC8346a) c157542.L$0;
                        try {
                            C8541r.m11034b(obj);
                            Expected expectedSuccess = Expected.INSTANCE.success(Unit.f64582a);
                            interfaceC8346a2.mo10874b(null);
                            return expectedSuccess;
                        } catch (Throwable th4) {
                            th2 = th4;
                            interfaceC8346a = interfaceC8346a2;
                            interfaceC8346a.mo10874b(null);
                            throw th2;
                        }
                    }
                    it = (Iterator) c157542.L$1;
                    InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c157542.L$0;
                    try {
                        C8541r.m11034b(obj);
                        interfaceC8346a = interfaceC8346a3;
                        while (it.hasNext()) {
                            try {
                                next = it.next();
                                iBasicAccountProviderStorage = this.storage;
                                j10 = this.accountDSID;
                                strMakeKey = makeKey(next);
                                c157542.L$0 = interfaceC8346a;
                                c157542.L$1 = it;
                                c157542.label = 2;
                                if (iBasicAccountProviderStorage.mo32504addCookieForAccountv3sQxsQ(j10, strMakeKey, next, c157542) == obj2) {
                                    return obj2;
                                }
                            } catch (Throwable th5) {
                                th3 = th5;
                                interfaceC8346a3 = interfaceC8346a;
                                th2 = th3;
                                interfaceC8346a = interfaceC8346a3;
                                interfaceC8346a.mo10874b(null);
                                throw th2;
                            }
                        }
                        c157542.L$0 = interfaceC8346a;
                        c157542.L$1 = null;
                        c157542.label = 3;
                        if (removeExpiredCookies(c157542) != obj2) {
                            interfaceC8346a2 = interfaceC8346a;
                            Expected expectedSuccess2 = Expected.INSTANCE.success(Unit.f64582a);
                            interfaceC8346a2.mo10874b(null);
                            return expectedSuccess2;
                        }
                        return obj2;
                    } catch (Throwable th6) {
                        th3 = th6;
                        th2 = th3;
                        interfaceC8346a = interfaceC8346a3;
                        interfaceC8346a.mo10874b(null);
                        throw th2;
                    }
                }
                InterfaceC8346a interfaceC8346a4 = (InterfaceC8346a) c157542.L$1;
                List<Cookie> list2 = (List) c157542.L$0;
                C8541r.m11034b(obj);
                interfaceC8346a = interfaceC8346a4;
                list = list2;
            }
            it = list.iterator();
            while (it.hasNext()) {
                next = it.next();
                iBasicAccountProviderStorage = this.storage;
                j10 = this.accountDSID;
                strMakeKey = makeKey(next);
                c157542.L$0 = interfaceC8346a;
                c157542.L$1 = it;
                c157542.label = 2;
                if (iBasicAccountProviderStorage.mo32504addCookieForAccountv3sQxsQ(j10, strMakeKey, next, c157542) == obj2) {
                    return obj2;
                }
            }
            c157542.L$0 = interfaceC8346a;
            c157542.L$1 = null;
            c157542.label = 3;
            if (removeExpiredCookies(c157542) != obj2) {
                interfaceC8346a2 = interfaceC8346a;
                Expected expectedSuccess3 = Expected.INSTANCE.success(Unit.f64582a);
                interfaceC8346a2.mo10874b(null);
                return expectedSuccess3;
            }
            return obj2;
        } catch (Throwable th7) {
            th2 = th7;
            interfaceC8346a.mo10874b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public Object clear(Continuation<? super Expected<Unit>> continuation) throws Throwable {
        C157551 c157551;
        InterfaceC8346a interfaceC8346a;
        InterfaceC8346a interfaceC8346a2;
        if (continuation instanceof C157551) {
            c157551 = (C157551) continuation;
            int i10 = c157551.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157551.label = i10 - Integer.MIN_VALUE;
            } else {
                c157551 = new C157551(continuation);
            }
        } else {
            c157551 = new C157551(continuation);
        }
        Object obj = c157551.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157551.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC8346a = this.mutex;
                c157551.L$0 = interfaceC8346a;
                c157551.label = 1;
                if (interfaceC8346a.mo10873a(c157551) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8346a2 = (InterfaceC8346a) c157551.L$0;
                try {
                    C8541r.m11034b(obj);
                    Expected expectedSuccess = Expected.INSTANCE.success(Unit.f64582a);
                    interfaceC8346a2.mo10874b(null);
                    return expectedSuccess;
                } catch (Throwable th2) {
                    interfaceC8346a = interfaceC8346a2;
                    th = th2;
                    interfaceC8346a.mo10874b(null);
                    throw th;
                }
            }
            InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c157551.L$0;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a3;
            IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
            long j10 = this.accountDSID;
            c157551.L$0 = interfaceC8346a;
            c157551.label = 2;
            if (iBasicAccountProviderStorage.mo32506removeAllCookieForAccount4PLdz1A(j10, c157551) != enumC18475a) {
                interfaceC8346a2 = interfaceC8346a;
                Expected expectedSuccess2 = Expected.INSTANCE.success(Unit.f64582a);
                interfaceC8346a2.mo10874b(null);
                return expectedSuccess2;
            }
            return enumC18475a;
        } catch (Throwable th3) {
            th = th3;
            interfaceC8346a.mo10874b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider] */
    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public Object getCookies(Continuation<? super Expected<List<Cookie>>> continuation) throws Throwable {
        C157561 c157561;
        ?? r10;
        InterfaceC8346a interfaceC8346a;
        Expected.Companion companion;
        Object objMo32505getCookieForAccount4PLdz1A;
        Expected.Companion companion2;
        if (continuation instanceof C157561) {
            c157561 = (C157561) continuation;
            int i10 = c157561.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157561.label = i10 - Integer.MIN_VALUE;
            } else {
                c157561 = new C157561(continuation);
            }
        } else {
            c157561 = new C157561(continuation);
        }
        Object obj = c157561.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = c157561.label;
        try {
            if (r11 == 0) {
                C8541r.m11034b(obj);
                InterfaceC8346a interfaceC8346a2 = this.mutex;
                c157561.L$0 = interfaceC8346a2;
                c157561.label = 1;
                if (interfaceC8346a2.mo10873a(c157561) != enumC18475a) {
                    interfaceC8346a = interfaceC8346a2;
                }
                return enumC18475a;
            }
            if (r11 != 1) {
                if (r11 != 2) {
                    if (r11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    companion2 = (Expected.Companion) c157561.L$1;
                    r10 = (InterfaceC8346a) c157561.L$0;
                    try {
                        C8541r.m11034b(obj);
                        r10 = r10;
                        Expected expectedSuccess = companion2.success(obj);
                        r10.mo10874b(null);
                        return expectedSuccess;
                    } catch (Throwable th2) {
                        th = th2;
                        r10.mo10874b(null);
                        throw th;
                    }
                }
                InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c157561.L$0;
                C8541r.m11034b(obj);
                r11 = interfaceC8346a3;
                companion = Expected.INSTANCE;
                IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
                long j10 = this.accountDSID;
                c157561.L$0 = r11;
                c157561.L$1 = companion;
                c157561.label = 3;
                objMo32505getCookieForAccount4PLdz1A = iBasicAccountProviderStorage.mo32505getCookieForAccount4PLdz1A(j10, c157561);
                if (objMo32505getCookieForAccount4PLdz1A != enumC18475a) {
                    obj = objMo32505getCookieForAccount4PLdz1A;
                    companion2 = companion;
                    r10 = r11;
                    Expected expectedSuccess2 = companion2.success(obj);
                    r10.mo10874b(null);
                    return expectedSuccess2;
                }
                return enumC18475a;
            }
            InterfaceC8346a interfaceC8346a4 = (InterfaceC8346a) c157561.L$0;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a4;
            c157561.L$0 = interfaceC8346a;
            c157561.label = 2;
            r11 = interfaceC8346a;
            if (removeExpiredCookies(c157561) != enumC18475a) {
                companion = Expected.INSTANCE;
                IBasicAccountProviderStorage iBasicAccountProviderStorage2 = this.storage;
                long j11 = this.accountDSID;
                c157561.L$0 = r11;
                c157561.L$1 = companion;
                c157561.label = 3;
                objMo32505getCookieForAccount4PLdz1A = iBasicAccountProviderStorage2.mo32505getCookieForAccount4PLdz1A(j11, c157561);
                if (objMo32505getCookieForAccount4PLdz1A != enumC18475a) {
                    obj = objMo32505getCookieForAccount4PLdz1A;
                    companion2 = companion;
                    r10 = r11;
                    Expected expectedSuccess3 = companion2.success(obj);
                    r10.mo10874b(null);
                    return expectedSuccess3;
                }
            }
            return enumC18475a;
        } catch (Throwable th3) {
            th = th3;
            r10 = r11;
        }
    }

    private BasicAccountProviderCookieProvider(InterfaceC8346a mutex, long j10, IBasicAccountProviderStorage storage) {
        C19981l.m26525g(mutex, "mutex");
        C19981l.m26525g(storage, "storage");
        this.mutex = mutex;
        this.accountDSID = j10;
        this.storage = storage;
    }
}
