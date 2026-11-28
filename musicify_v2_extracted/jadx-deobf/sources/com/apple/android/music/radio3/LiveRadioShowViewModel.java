package com.apple.android.music.radio3;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9165e0;
import bi.C10056H;
import bi.C10075n;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p087E.C0911a;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p355Qj.C4877m0;
import p355Qj.C4900y;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ1\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/radio3/LiveRadioShowViewModel;", "Landroidx/lifecycle/b0;", "", "parentId", "<init>", "(Ljava/lang/String;)V", "", "delayMs", "", "scheduleRefresh", "(J)V", "", "paramsToAdd", "queryParams", "(Ljava/util/Map;)Ljava/util/Map;", "LPj/h;", "loadPage", "LPj/h;", "LNj/r0;", "refreshJob", "LNj/r0;", "LQj/x0;", "Lcom/apple/android/music/radio3/e;", "scheduleUiStateFlow", "LQj/x0;", "getScheduleUiStateFlow", "()LQj/x0;", "getScheduleUiStateFlow$annotations", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LiveRadioShowViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final InterfaceC4682h<Unit> loadPage;
    private InterfaceC4124r0 refreshJob;
    private final InterfaceC4899x0<InterfaceC14297e> scheduleUiStateFlow;

    /* JADX INFO: renamed from: com.apple.android.music.radio3.LiveRadioShowViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14266a implements C9165e0.c {

        /* JADX INFO: renamed from: a */
        public final String f49558a;

        public C14266a(String str) {
            this.f49558a = str;
        }

        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            return new LiveRadioShowViewModel(this.f49558a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.LiveRadioShowViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.LiveRadioShowViewModel$scheduleRefresh$1", m24904f = "LiveRadioShowViewModel.kt", m24905l = {94, 95}, m24906m = "invokeSuspend")
    public static final class C14267b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49559a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f49560b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LiveRadioShowViewModel f49561c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14267b(long j10, LiveRadioShowViewModel liveRadioShowViewModel, Continuation<? super C14267b> continuation) {
            super(2, continuation);
            this.f49560b = j10;
            this.f49561c = liveRadioShowViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14267b(this.f49560b, this.f49561c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14267b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r6.mo6942I(r1, r5) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49559a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f49559a = 1;
                if (C4075S.m6178b(this.f49560b, this) != enumC18475a) {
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
            InterfaceC4682h interfaceC4682h = this.f49561c.loadPage;
            Unit unit = Unit.f64582a;
            this.f49559a = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.LiveRadioShowViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.LiveRadioShowViewModel$scheduleUiStateFlow$1", m24904f = "LiveRadioShowViewModel.kt", m24905l = {35}, m24906m = "invokeSuspend")
    public static final class C14268c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49562a;

        public C14268c(Continuation<? super C14268c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LiveRadioShowViewModel.this.new C14268c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C14268c) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49562a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = LiveRadioShowViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f49562a = 1;
                if (interfaceC4682h.mo6942I(unit, this) == enumC18475a) {
                    return enumC18475a;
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

    /* JADX INFO: renamed from: com.apple.android.music.radio3.LiveRadioShowViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.LiveRadioShowViewModel$scheduleUiStateFlow$2$1", m24904f = "LiveRadioShowViewModel.kt", m24905l = {40, 45, 65, 80}, m24906m = "invokeSuspend")
    public static final class C14269d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super InterfaceC14297e>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC14297e f49564a;

        /* JADX INFO: renamed from: b */
        public int f49565b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f49566c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f49567d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LiveRadioShowViewModel f49568e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14269d(LiveRadioShowViewModel liveRadioShowViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f49567d = str;
            this.f49568e = liveRadioShowViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14269d c14269d = new C14269d(this.f49568e, this.f49567d, continuation);
            c14269d.f49566c = obj;
            return c14269d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super InterfaceC14297e> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C14269d) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:73:0x0101 A[Catch: Exception -> 0x0035, TryCatch #1 {Exception -> 0x0035, blocks: (B:15:0x002f, B:27:0x006f, B:29:0x0073, B:31:0x0079, B:33:0x007c, B:35:0x0082, B:39:0x008d, B:41:0x0093, B:43:0x009d, B:45:0x00a3, B:47:0x00ac, B:49:0x00b4, B:51:0x00ba, B:54:0x00c1, B:57:0x00cd, B:58:0x00d0, B:59:0x00d4, B:62:0x00e0, B:71:0x00f0, B:80:0x0114, B:72:0x00f6, B:73:0x0101, B:75:0x0105, B:77:0x010b, B:79:0x0111, B:24:0x0057), top: B:109:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:75:0x0105 A[Catch: Exception -> 0x0035, TryCatch #1 {Exception -> 0x0035, blocks: (B:15:0x002f, B:27:0x006f, B:29:0x0073, B:31:0x0079, B:33:0x007c, B:35:0x0082, B:39:0x008d, B:41:0x0093, B:43:0x009d, B:45:0x00a3, B:47:0x00ac, B:49:0x00b4, B:51:0x00ba, B:54:0x00c1, B:57:0x00cd, B:58:0x00d0, B:59:0x00d4, B:62:0x00e0, B:71:0x00f0, B:80:0x0114, B:72:0x00f6, B:73:0x0101, B:75:0x0105, B:77:0x010b, B:79:0x0111, B:24:0x0057), top: B:109:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0110  */
        /* JADX WARN: Code duplicated, block: B:83:0x0121  */
        /* JADX WARN: Code duplicated, block: B:86:0x012a A[Catch: Exception -> 0x0163, TryCatch #2 {Exception -> 0x0163, blocks: (B:12:0x0026, B:84:0x0126, B:86:0x012a, B:88:0x0136, B:90:0x013c, B:96:0x0159, B:97:0x015d, B:99:0x0160, B:93:0x0143), top: B:111:0x0026, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:88:0x0136 A[Catch: Exception -> 0x0163, TryCatch #2 {Exception -> 0x0163, blocks: (B:12:0x0026, B:84:0x0126, B:86:0x012a, B:88:0x0136, B:90:0x013c, B:96:0x0159, B:97:0x015d, B:99:0x0160, B:93:0x0143), top: B:111:0x0026, inners: #0 }] */
        /* JADX WARN: Code restructure failed: missing block: B:102:0x0172, code lost:
        
            if (r4.emit(r2, r18) == r1) goto L103;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
        
            if (r2.emit(r3, r18) == r1) goto L103;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v21 */
        /* JADX WARN: Type inference failed for: r2v5, types: [Qj.h, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v19 */
        /* JADX WARN: Type inference failed for: r4v2, types: [Qj.h] */
        /* JADX WARN: Type inference failed for: r4v20 */
        /* JADX WARN: Type inference failed for: r4v22, types: [Qj.h] */
        /* JADX WARN: Type inference failed for: r4v23 */
        /* JADX WARN: Type inference failed for: r4v5 */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ?? r10;
            Object objMo30601b0;
            MediaApiResponse mediaApiResponse;
            InterfaceC14297e aVar;
            List listM14379m0;
            Error[] errors;
            InterfaceC14297e interfaceC14297e;
            Error[] errors2;
            MediaEntity[] mediaEntityArr;
            boolean z10;
            Map<String, Relationship> relationships;
            Relationship relationship;
            MediaEntity[] entities;
            String endTime;
            Instant instant;
            MediaEntity mediaEntity;
            Attributes attributes;
            String endTime2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            ?? r11 = this.f49565b;
            LiveRadioShowViewModel liveRadioShowViewModel = this.f49568e;
            try {
                if (r11 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f49566c;
                    String str = this.f49567d;
                    if (str == null) {
                        InterfaceC14297e.a aVar2 = new InterfaceC14297e.a(null);
                        this.f49565b = 1;
                    } else {
                        InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
                        Map mapQueryParams$default = LiveRadioShowViewModel.queryParams$default(liveRadioShowViewModel, null, 1, null);
                        this.f49566c = interfaceC4866h;
                        this.f49565b = 2;
                        objMo30601b0 = ((C24445Q) interfaceC24474aM1576h).mo30601b0(this, "stations", str, mapQueryParams$default);
                        r11 = interfaceC4866h;
                        if (objMo30601b0 != enumC18475a) {
                            mediaApiResponse = (MediaApiResponse) objMo30601b0;
                            if (mediaApiResponse == null) {
                                if (mediaApiResponse != null) {
                                    listM14379m0 = null;
                                } else {
                                    listM14379m0 = null;
                                }
                                aVar = new InterfaceC14297e.a(listM14379m0);
                            } else {
                                if (mediaApiResponse != null) {
                                    listM14379m0 = null;
                                } else {
                                    listM14379m0 = null;
                                }
                                aVar = new InterfaceC14297e.a(listM14379m0);
                            }
                            this.f49566c = r11;
                            this.f49564a = aVar;
                            this.f49565b = 3;
                            if (r11.emit(aVar, this) != enumC18475a) {
                                InterfaceC14297e interfaceC14297e2 = aVar;
                                r10 = r11;
                                interfaceC14297e = interfaceC14297e2;
                                if (interfaceC14297e instanceof InterfaceC14297e.c) {
                                    mediaEntity = (MediaEntity) C10083v.m14448d0(((InterfaceC14297e.c) interfaceC14297e).f49618b);
                                    if (mediaEntity != null) {
                                    }
                                    return Unit.f64582a;
                                }
                            }
                        }
                    }
                    return enumC18475a;
                }
                if (r11 != 1) {
                    if (r11 == 2) {
                        InterfaceC4866h interfaceC4866h2 = (InterfaceC4866h) this.f49566c;
                        C8541r.m11034b(obj);
                        objMo30601b0 = obj;
                        r11 = interfaceC4866h2;
                        mediaApiResponse = (MediaApiResponse) objMo30601b0;
                        if (mediaApiResponse == null && ((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                            MediaEntity[] data = mediaApiResponse.getData();
                            MediaEntity mediaEntity2 = data != null ? (MediaEntity) C10075n.m14359S(data) : null;
                            if (mediaEntity2 == null || (relationships = mediaEntity2.getRelationships()) == null || (relationship = relationships.get(RadioStation.Relationship.EVENTS)) == null || (entities = relationship.getEntities()) == null) {
                                mediaEntityArr = null;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                for (MediaEntity mediaEntity3 : entities) {
                                    Attributes attributes2 = mediaEntity3.getAttributes();
                                    if ((attributes2 == null || (endTime = attributes2.getEndTime()) == null || (instant = Instant.parse(endTime)) == null) ? false : Instant.now().isBefore(instant)) {
                                        arrayList.add(mediaEntity3);
                                    }
                                }
                                mediaEntityArr = (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
                            }
                            if (mediaEntityArr != null) {
                                z10 = mediaEntityArr.length == 0;
                            }
                            aVar = z10 ? new InterfaceC14297e.a(null) : new InterfaceC14297e.c(mediaEntity2, C10075n.m14379m0(mediaEntityArr));
                        } else {
                            if (mediaApiResponse != null || (errors = mediaApiResponse.getErrors()) == null) {
                                listM14379m0 = null;
                            } else {
                                listM14379m0 = C10075n.m14379m0(errors);
                            }
                            aVar = new InterfaceC14297e.a(listM14379m0);
                        }
                        this.f49566c = r11;
                        this.f49564a = aVar;
                        this.f49565b = 3;
                        if (r11.emit(aVar, this) != enumC18475a) {
                            InterfaceC14297e interfaceC14297e3 = aVar;
                            r10 = r11;
                            interfaceC14297e = interfaceC14297e3;
                            if (interfaceC14297e instanceof InterfaceC14297e.c) {
                                mediaEntity = (MediaEntity) C10083v.m14448d0(((InterfaceC14297e.c) interfaceC14297e).f49618b);
                                if (mediaEntity != null) {
                                }
                                return Unit.f64582a;
                            }
                        }
                        return enumC18475a;
                    }
                    if (r11 == 3) {
                        interfaceC14297e = this.f49564a;
                        r10 = (InterfaceC4866h) this.f49566c;
                        try {
                            C8541r.m11034b(obj);
                            r10 = r10;
                            if (interfaceC14297e instanceof InterfaceC14297e.c) {
                                mediaEntity = (MediaEntity) C10083v.m14448d0(((InterfaceC14297e.c) interfaceC14297e).f49618b);
                                if (mediaEntity != null || (attributes = mediaEntity.getAttributes()) == null || (endTime2 = attributes.getEndTime()) == null) {
                                    return Unit.f64582a;
                                }
                                try {
                                    long millis = Duration.between(Instant.now(), Instant.parse(endTime2)).toMillis();
                                    if (millis > 0) {
                                        liveRadioShowViewModel.scheduleRefresh(millis);
                                    }
                                } catch (Exception unused) {
                                    return Unit.f64582a;
                                }
                            }
                        } catch (Exception unused2) {
                            InterfaceC14297e.a aVar3 = new InterfaceC14297e.a(null);
                            this.f49566c = null;
                            this.f49564a = null;
                            this.f49565b = 4;
                        }
                    } else if (r11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                C8541r.m11034b(obj);
            } catch (Exception unused3) {
                r10 = r11;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.LiveRadioShowViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.LiveRadioShowViewModel$special$$inlined$flatMapLatest$1", m24904f = "LiveRadioShowViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C14270e extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC14297e>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49569a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f49570b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f49571c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f49572d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LiveRadioShowViewModel f49573e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14270e(LiveRadioShowViewModel liveRadioShowViewModel, String str, Continuation continuation) {
            super(3, continuation);
            this.f49572d = str;
            this.f49573e = liveRadioShowViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC14297e> interfaceC4866h, Unit unit, Continuation<? super Unit> continuation) {
            C14270e c14270e = new C14270e(this.f49573e, this.f49572d, continuation);
            c14270e.f49570b = interfaceC4866h;
            c14270e.f49571c = unit;
            return c14270e.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49569a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f49570b;
                C4877m0 c4877m0 = new C4877m0(new C14269d(this.f49573e, this.f49572d, null));
                this.f49569a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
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

    public LiveRadioShowViewModel(String str) {
        C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
        this.loadPage = c4677cM6971a;
        this.scheduleUiStateFlow = C12947Q0.m16667E(C12947Q0.m16670H(new C4900y(C12947Q0.m16666D(c4677cM6971a), new C14268c(null)), new C14270e(this, str, null)), C9161c0.m12808a(this), InterfaceC4893u0.a.m7129a(2), InterfaceC14297e.b.f49616a);
    }

    private final Map<String, String> queryParams(Map<String, String> paramsToAdd) {
        HashMap mapM14323r = C10056H.m14323r(new Pair("platform", "android"), new Pair("extend[stations]", "editorialArtwork"), new Pair("include[stations]", RadioStation.Relationship.EVENTS), new Pair("art[url]", "c"));
        mapM14323r.putAll(paramsToAdd);
        return mapM14323r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Map queryParams$default(LiveRadioShowViewModel liveRadioShowViewModel, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = C10086y.f36820a;
        }
        return liveRadioShowViewModel.queryParams(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleRefresh(long delayMs) {
        InterfaceC4124r0 interfaceC4124r0 = this.refreshJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.refreshJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14267b(delayMs, this, null), 3);
    }

    public final InterfaceC4899x0<InterfaceC14297e> getScheduleUiStateFlow() {
        return this.scheduleUiStateFlow;
    }

    public static /* synthetic */ void getScheduleUiStateFlow$annotations() {
    }
}
