package p389Sb;

import ai.C8541r;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import bi.C10075n;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadedEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadingEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonLoadingEvent;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Movie;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p083Dh.InterfaceC0870b;
import p097E9.C1040b;
import p1000zh.AbstractC25927m;
import p118F9.C1369o;
import p212K.C2996b0;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p436Uj.C6877d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;
import p984z0.C25506A0;
import p984z0.C25512C0;
import p984z0.C25641z0;
import p993z9.C25772j;

/* JADX INFO: renamed from: Sb.i5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6072i5 {

    /* JADX INFO: renamed from: o */
    public static final Set<EnumC23303d> f20474o = C10075n.m14383q0(new EnumC23303d[]{EnumC23303d.SERVICE_CANCEL_ALL, EnumC23303d.SERVICE_COMPLETE_ALL, EnumC23303d.SERVICE_OUT_OF_STORAGE, EnumC23303d.SERVICE_PAUSED});

    /* JADX INFO: renamed from: a */
    public final C25506A0 f20475a = new C25506A0(100);

    /* JADX INFO: renamed from: b */
    public final C25641z0 f20476b = new C25641z0(-1.0f);

    /* JADX INFO: renamed from: c */
    public final C25512C0 f20477c = C0558f.m1093h(Boolean.FALSE);

    /* JADX INFO: renamed from: d */
    public final C25512C0 f20478d = C0558f.m1093h(0L);

    /* JADX INFO: renamed from: e */
    public final C25512C0 f20479e = C0558f.m1093h(null);

    /* JADX INFO: renamed from: f */
    public C6093l5 f20480f;

    /* JADX INFO: renamed from: g */
    public volatile boolean f20481g;

    /* JADX INFO: renamed from: h */
    public volatile long f20482h;

    /* JADX INFO: renamed from: i */
    public C6877d f20483i;

    /* JADX INFO: renamed from: j */
    public C4059J0 f20484j;

    /* JADX INFO: renamed from: k */
    public C4059J0 f20485k;

    /* JADX INFO: renamed from: l */
    public C4059J0 f20486l;

    /* JADX INFO: renamed from: m */
    public Handler f20487m;

    /* JADX INFO: renamed from: n */
    public boolean f20488n;

    /* JADX INFO: renamed from: Sb.i5$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20489a;

        static {
            int[] iArr = new int[EnumC23303d.values().length];
            try {
                iArr[EnumC23303d.CANCEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23303d.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23303d.START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23303d.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23303d.REQUEST_RECEIVED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23303d.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC23303d.SERVICE_PAUSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC23303d.SERVICE_COMPLETE_ALL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC23303d.SERVICE_CANCEL_ALL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC23303d.SERVICE_OUT_OF_STORAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f20489a = iArr;
        }
    }

    /* JADX INFO: renamed from: Sb.i5$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$refreshEntityAndUpdateState$1", m24904f = "TrackActionButtonStateHolder.kt", m24905l = {C13449BR.skipTopPadding, C13449BR.sortOrdering}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f20490a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaApiQueryCmd f20491b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f20492c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaEntity f20493d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C6072i5 f20494e;

        /* JADX INFO: renamed from: Sb.i5$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC4864g<MediaApiResponse> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4864g f20495a;

            /* JADX INFO: renamed from: Sb.i5$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26025a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f20496a;

                /* JADX INFO: renamed from: Sb.i5$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$refreshEntityAndUpdateState$1$invokeSuspend$$inlined$filter$1$2", m24904f = "TrackActionButtonStateHolder.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26026a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f20497a;

                    /* JADX INFO: renamed from: b */
                    public int f20498b;

                    public C26026a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f20497a = obj;
                        this.f20498b |= Integer.MIN_VALUE;
                        return C26025a.this.emit(null, this);
                    }
                }

                public C26025a(InterfaceC4866h interfaceC4866h) {
                    this.f20496a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26026a c26026a;
                    MediaEntity[] data;
                    if (continuation instanceof C26026a) {
                        c26026a = (C26026a) continuation;
                        int i10 = c26026a.f20498b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26026a.f20498b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26026a = new C26026a(continuation);
                        }
                    } else {
                        c26026a = new C26026a(continuation);
                    }
                    Object obj2 = c26026a.f20497a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26026a.f20498b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                            if (!(data.length == 0)) {
                                c26026a.f20498b = 1;
                                if (this.f20496a.emit(obj, c26026a) == enumC18475a) {
                                    return enumC18475a;
                                }
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public a(InterfaceC4864g interfaceC4864g) {
                this.f20495a = interfaceC4864g;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f20495a.collect(new C26025a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MediaApiQueryCmd mediaApiQueryCmd, String str, MediaEntity mediaEntity, C6072i5 c6072i5, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f20491b = mediaApiQueryCmd;
            this.f20492c = str;
            this.f20493d = mediaEntity;
            this.f20494e = c6072i5;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f20491b, this.f20492c, this.f20493d, this.f20494e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
        
            if (r7 == r0) goto L16;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            LibraryAttributes libraryAttributes;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f20490a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f20490a = 1;
                    if (C4075S.m6178b(150L, this) != enumC18475a) {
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
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
                if (mediaEntity == null) {
                    this.f20493d.getId();
                    return Unit.f64582a;
                }
                C6072i5 c6072i5 = this.f20494e;
                Set<EnumC23303d> set = C6072i5.f20474o;
                MediaEntity mediaEntityM8415f = c6072i5.m8415f();
                if (!C19981l.m26521c(mediaEntityM8415f != null ? mediaEntityM8415f.getId() : null, this.f20493d.getId())) {
                    this.f20493d.getId();
                    MediaEntity mediaEntityM8415f2 = this.f20494e.m8415f();
                    if (mediaEntityM8415f2 != null) {
                        mediaEntityM8415f2.getId();
                    }
                    mediaEntity.getId();
                    return Unit.f64582a;
                }
                LibraryAttributes libraryAttributes2 = this.f20493d.getLibraryAttributes();
                LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
                this.f20493d.getId();
                mediaEntity.getId();
                mediaEntity.getPersistentId();
                if (libraryAttributes3 != null) {
                    libraryAttributes3.getInMyLibrary();
                }
                if (libraryAttributes3 != null) {
                    libraryAttributes3.getIsDownloaded();
                }
                if (libraryAttributes3 != null) {
                    new Integer(libraryAttributes3.getActionButtonState());
                }
                if (libraryAttributes2 != null) {
                    libraryAttributes2.getInMyLibrary();
                }
                if (libraryAttributes2 != null) {
                    libraryAttributes2.getIsDownloaded();
                }
                this.f20494e.f20479e.setValue(mediaEntity);
                Long persistentId = mediaEntity.getPersistentId();
                long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                this.f20494e.f20478d.setValue(Long.valueOf(jLongValue));
                this.f20494e.f20482h = jLongValue;
                this.f20494e.m8414d(mediaEntity);
                this.f20493d.getId();
                this.f20494e.f20475a.mo31950p();
                if (this.f20494e.f20488n && (libraryAttributes = mediaEntity.getLibraryAttributes()) != null && libraryAttributes.getInMyLibrary()) {
                    this.f20494e.m8423n(false);
                }
                return Unit.f64582a;
                a aVar = new a(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(this.f20491b));
                this.f20490a = 2;
                obj = C12947Q0.m16694x(aVar, this);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                e11.getMessage();
            }
        }
    }

    /* JADX INFO: renamed from: Sb.i5$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$syncLibraryStateFromMediaLibrary$1", m24904f = "TrackActionButtonStateHolder.kt", m24905l = {498, 503}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f20500a;

        /* JADX INFO: renamed from: b */
        public int f20501b;

        /* JADX INFO: renamed from: c */
        public int f20502c;

        /* JADX INFO: renamed from: d */
        public boolean f20503d;

        /* JADX INFO: renamed from: e */
        public C6072i5 f20504e;

        /* JADX INFO: renamed from: f */
        public String f20505f;

        /* JADX INFO: renamed from: g */
        public MediaEntity f20506g;

        /* JADX INFO: renamed from: h */
        public int f20507h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f20508j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f20509k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C6072i5 f20510l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, String str, C6072i5 c6072i5, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f20508j = z10;
            this.f20509k = str;
            this.f20510l = c6072i5;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f20508j, this.f20509k, this.f20510l, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0050 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:22:0x0052 A[Catch: Exception -> 0x00cb, CancellationException -> 0x00ce, TryCatch #2 {CancellationException -> 0x00ce, Exception -> 0x00cb, blocks: (B:7:0x0018, B:40:0x00a4, B:42:0x00a8, B:44:0x00b2, B:46:0x00c3, B:47:0x00c6, B:22:0x0052, B:29:0x0075, B:31:0x007d, B:33:0x0080, B:35:0x008a, B:37:0x008d, B:12:0x0035, B:15:0x003c, B:19:0x0043), top: B:55:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x006c  */
        /* JADX WARN: Code duplicated, block: B:25:0x006d  */
        /* JADX WARN: Code duplicated, block: B:28:0x0073  */
        /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: Exception -> 0x00cb, CancellationException -> 0x00ce, TryCatch #2 {CancellationException -> 0x00ce, Exception -> 0x00cb, blocks: (B:7:0x0018, B:40:0x00a4, B:42:0x00a8, B:44:0x00b2, B:46:0x00c3, B:47:0x00c6, B:22:0x0052, B:29:0x0075, B:31:0x007d, B:33:0x0080, B:35:0x008a, B:37:0x008d, B:12:0x0035, B:15:0x003c, B:19:0x0043), top: B:55:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x0080 A[Catch: Exception -> 0x00cb, CancellationException -> 0x00ce, TryCatch #2 {CancellationException -> 0x00ce, Exception -> 0x00cb, blocks: (B:7:0x0018, B:40:0x00a4, B:42:0x00a8, B:44:0x00b2, B:46:0x00c3, B:47:0x00c6, B:22:0x0052, B:29:0x0075, B:31:0x007d, B:33:0x0080, B:35:0x008a, B:37:0x008d, B:12:0x0035, B:15:0x003c, B:19:0x0043), top: B:55:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x008a A[Catch: Exception -> 0x00cb, CancellationException -> 0x00ce, TryCatch #2 {CancellationException -> 0x00ce, Exception -> 0x00cb, blocks: (B:7:0x0018, B:40:0x00a4, B:42:0x00a8, B:44:0x00b2, B:46:0x00c3, B:47:0x00c6, B:22:0x0052, B:29:0x0075, B:31:0x007d, B:33:0x0080, B:35:0x008a, B:37:0x008d, B:12:0x0035, B:15:0x003c, B:19:0x0043), top: B:55:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x008d A[Catch: Exception -> 0x00cb, CancellationException -> 0x00ce, TryCatch #2 {CancellationException -> 0x00ce, Exception -> 0x00cb, blocks: (B:7:0x0018, B:40:0x00a4, B:42:0x00a8, B:44:0x00b2, B:46:0x00c3, B:47:0x00c6, B:22:0x0052, B:29:0x0075, B:31:0x007d, B:33:0x0080, B:35:0x008a, B:37:0x008d, B:12:0x0035, B:15:0x003c, B:19:0x0043), top: B:55:0x0006 }] */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
        
            if (r15 == r0) goto L39;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00a1 -> B:8:0x001b). Please report as a decompilation issue!!! */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i10;
            int i11;
            C6072i5 c6072i5;
            String str;
            boolean z10;
            int i12;
            boolean z11;
            int i13;
            MediaEntity mediaEntityM8415f;
            int i14;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i15 = this.f20507h;
            try {
                if (i15 == 0) {
                    C8541r.m11034b(obj);
                    boolean z12 = this.f20508j;
                    i10 = z12 ? 4 : 1;
                    i11 = 0;
                    c6072i5 = this.f20510l;
                    str = this.f20509k;
                    z10 = z12;
                    if (i11 < i10) {
                        if (z10) {
                            this.f20504e = c6072i5;
                            this.f20505f = str;
                            this.f20506g = null;
                            this.f20500a = i10;
                            this.f20503d = z10;
                            this.f20501b = i11;
                            this.f20502c = i11;
                            this.f20507h = 1;
                            if (C4075S.m6178b(200 << i11, this) == enumC18475a) {
                                i14 = i11;
                                i12 = i11;
                                i11 = i14;
                                z11 = z10;
                                i13 = i10;
                                Set<EnumC23303d> set = C6072i5.f20474o;
                                mediaEntityM8415f = c6072i5.m8415f();
                                if (mediaEntityM8415f == null) {
                                    return Unit.f64582a;
                                }
                                if (!C19981l.m26521c(C6072i5.m8413e(mediaEntityM8415f), str)) {
                                    return Unit.f64582a;
                                }
                                this.f20504e = c6072i5;
                                this.f20505f = str;
                                this.f20506g = mediaEntityM8415f;
                                this.f20500a = i13;
                                this.f20503d = z11;
                                this.f20501b = i11;
                                this.f20502c = i12;
                                this.f20507h = 2;
                                obj = C6072i5.m8411b(c6072i5, mediaEntityM8415f, this);
                            }
                        } else {
                            i12 = i11;
                            z11 = z10;
                            i13 = i10;
                            Set<EnumC23303d> set2 = C6072i5.f20474o;
                            mediaEntityM8415f = c6072i5.m8415f();
                            if (mediaEntityM8415f == null) {
                                return Unit.f64582a;
                            }
                            if (!C19981l.m26521c(C6072i5.m8413e(mediaEntityM8415f), str)) {
                                return Unit.f64582a;
                            }
                            this.f20504e = c6072i5;
                            this.f20505f = str;
                            this.f20506g = mediaEntityM8415f;
                            this.f20500a = i13;
                            this.f20503d = z11;
                            this.f20501b = i11;
                            this.f20502c = i12;
                            this.f20507h = 2;
                            obj = C6072i5.m8411b(c6072i5, mediaEntityM8415f, this);
                        }
                        return enumC18475a;
                    }
                    return Unit.f64582a;
                }
                if (i15 == 1) {
                    i11 = this.f20502c;
                    i14 = this.f20501b;
                    z10 = this.f20503d;
                    i10 = this.f20500a;
                    str = this.f20505f;
                    c6072i5 = this.f20504e;
                    C8541r.m11034b(obj);
                    i12 = i11;
                    i11 = i14;
                    z11 = z10;
                    i13 = i10;
                    Set<EnumC23303d> set3 = C6072i5.f20474o;
                    mediaEntityM8415f = c6072i5.m8415f();
                    if (mediaEntityM8415f == null) {
                        return Unit.f64582a;
                    }
                    if (!C19981l.m26521c(C6072i5.m8413e(mediaEntityM8415f), str)) {
                        return Unit.f64582a;
                    }
                    this.f20504e = c6072i5;
                    this.f20505f = str;
                    this.f20506g = mediaEntityM8415f;
                    this.f20500a = i13;
                    this.f20503d = z11;
                    this.f20501b = i11;
                    this.f20502c = i12;
                    this.f20507h = 2;
                    obj = C6072i5.m8411b(c6072i5, mediaEntityM8415f, this);
                } else {
                    if (i15 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = this.f20501b;
                    z11 = this.f20503d;
                    i13 = this.f20500a;
                    mediaEntityM8415f = this.f20506g;
                    str = this.f20505f;
                    c6072i5 = this.f20504e;
                    C8541r.m11034b(obj);
                }
                int i16 = i13;
                z10 = z11;
                MediaEntity mediaEntity = mediaEntityM8415f;
                i10 = i16;
                CollectionItemView collectionItemView = (CollectionItemView) obj;
                if (collectionItemView != null && collectionItemView.getPersistentId() != 0) {
                    collectionItemView.getPersistentId();
                    collectionItemView.isDownloaded();
                    C6072i5.m8410a(c6072i5, mediaEntity, collectionItemView);
                    if (c6072i5.f20475a.mo31950p() != 2) {
                        c6072i5.m8414d(mediaEntity);
                    }
                    return Unit.f64582a;
                }
                i11++;
                if (i11 < i10) {
                    if (z10) {
                        this.f20504e = c6072i5;
                        this.f20505f = str;
                        this.f20506g = null;
                        this.f20500a = i10;
                        this.f20503d = z10;
                        this.f20501b = i11;
                        this.f20502c = i11;
                        this.f20507h = 1;
                        if (C4075S.m6178b(200 << i11, this) == enumC18475a) {
                            i14 = i11;
                            i12 = i11;
                            i11 = i14;
                            z11 = z10;
                            i13 = i10;
                            Set<EnumC23303d> set4 = C6072i5.f20474o;
                            mediaEntityM8415f = c6072i5.m8415f();
                            if (mediaEntityM8415f == null) {
                                return Unit.f64582a;
                            }
                            if (!C19981l.m26521c(C6072i5.m8413e(mediaEntityM8415f), str)) {
                                return Unit.f64582a;
                            }
                            this.f20504e = c6072i5;
                            this.f20505f = str;
                            this.f20506g = mediaEntityM8415f;
                            this.f20500a = i13;
                            this.f20503d = z11;
                            this.f20501b = i11;
                            this.f20502c = i12;
                            this.f20507h = 2;
                            obj = C6072i5.m8411b(c6072i5, mediaEntityM8415f, this);
                        }
                    } else {
                        i12 = i11;
                        z11 = z10;
                        i13 = i10;
                        Set<EnumC23303d> set5 = C6072i5.f20474o;
                        mediaEntityM8415f = c6072i5.m8415f();
                        if (mediaEntityM8415f == null) {
                            return Unit.f64582a;
                        }
                        if (!C19981l.m26521c(C6072i5.m8413e(mediaEntityM8415f), str)) {
                            return Unit.f64582a;
                        }
                        this.f20504e = c6072i5;
                        this.f20505f = str;
                        this.f20506g = mediaEntityM8415f;
                        this.f20500a = i13;
                        this.f20503d = z11;
                        this.f20501b = i11;
                        this.f20502c = i12;
                        this.f20507h = 2;
                        obj = C6072i5.m8411b(c6072i5, mediaEntityM8415f, this);
                    }
                    return enumC18475a;
                }
                return Unit.f64582a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028 A[PHI: r3
      0x0028: PHI (r3v16 com.apple.android.music.mediaapi.models.internals.LibraryAttributes) = 
      (r3v8 com.apple.android.music.mediaapi.models.internals.LibraryAttributes)
      (r3v20 com.apple.android.music.mediaapi.models.internals.LibraryAttributes)
     binds: [B:22:0x0037, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public static final void m8410a(C6072i5 c6072i5, MediaEntity mediaEntity, CollectionItemView collectionItemView) {
        LibraryAttributes libraryAttributes;
        c6072i5.getClass();
        LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
        boolean z10 = mediaEntity instanceof Album;
        LibraryAttributes itemLibraryAttributes = null;
        if (z10) {
            libraryAttributes = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
            if (libraryAttributes == null) {
                AlbumCollectionItem albumCollectionItem = collectionItemView instanceof AlbumCollectionItem ? (AlbumCollectionItem) collectionItemView : null;
                if (albumCollectionItem != null) {
                    itemLibraryAttributes = new AlbumLibraryAttributes(albumCollectionItem);
                }
            } else {
                itemLibraryAttributes = libraryAttributes;
            }
        } else if (mediaEntity instanceof Playlist) {
            libraryAttributes = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
            if (libraryAttributes == null) {
                PlaylistCollectionItem playlistCollectionItem = collectionItemView instanceof PlaylistCollectionItem ? (PlaylistCollectionItem) collectionItemView : null;
                if (playlistCollectionItem != null) {
                    itemLibraryAttributes = new PlaylistLibraryAttributes(playlistCollectionItem);
                }
            } else {
                itemLibraryAttributes = libraryAttributes;
            }
        } else if (libraryAttributes2 == null) {
            BasePlaybackItem basePlaybackItem = collectionItemView instanceof BasePlaybackItem ? (BasePlaybackItem) collectionItemView : null;
            if (basePlaybackItem != null) {
                itemLibraryAttributes = new ItemLibraryAttributes(basePlaybackItem);
            }
        } else {
            itemLibraryAttributes = libraryAttributes2;
        }
        if (itemLibraryAttributes != null) {
            libraryAttributes2 = itemLibraryAttributes;
        } else if (libraryAttributes2 == null) {
            libraryAttributes2 = new LibraryAttributes(collectionItemView.getPersistentId());
        }
        if (z10 && !(libraryAttributes2 instanceof AlbumLibraryAttributes)) {
            mediaEntity.getId();
            return;
        }
        libraryAttributes2.setPersistentId(collectionItemView.getPersistentId());
        libraryAttributes2.setInMyLibrary(true);
        libraryAttributes2.setDownloaded(collectionItemView.isDownloaded());
        if ((libraryAttributes2 instanceof AlbumLibraryAttributes) && (collectionItemView instanceof AlbumCollectionItem)) {
            AlbumLibraryAttributes albumLibraryAttributes = (AlbumLibraryAttributes) libraryAttributes2;
            AlbumCollectionItem albumCollectionItem2 = (AlbumCollectionItem) collectionItemView;
            albumLibraryAttributes.setLibraryItemCount(albumCollectionItem2.getItemCount());
            albumLibraryAttributes.setDownloadedItemCount(albumCollectionItem2.getDownloadedItemCount());
        }
        mediaEntity.setLibraryAttributes(libraryAttributes2);
        c6072i5.f20478d.setValue(Long.valueOf(collectionItemView.getPersistentId()));
        c6072i5.f20482h = collectionItemView.getPersistentId();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m8411b(C6072i5 c6072i5, MediaEntity mediaEntity, AbstractC18775c abstractC18775c) {
        C6107n5 c6107n5;
        BaseContentItem baseContentItem;
        Object objM8418i;
        if (abstractC18775c instanceof C6107n5) {
            c6107n5 = (C6107n5) abstractC18775c;
            int i10 = c6107n5.f20607f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6107n5.f20607f = i10 - Integer.MIN_VALUE;
            } else {
                c6107n5 = new C6107n5(c6072i5, abstractC18775c);
            }
        } else {
            c6107n5 = new C6107n5(c6072i5, abstractC18775c);
        }
        Object obj = c6107n5.f20605d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6107n5.f20607f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(new Bundle(), false);
            baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
            if (baseContentItem == null) {
                mediaEntity.getId();
                return null;
            }
            c6107n5.f20602a = c6072i5;
            c6107n5.f20603b = mediaEntity;
            c6107n5.f20604c = baseContentItem;
            c6107n5.f20607f = 1;
            objM8418i = c6072i5.m8418i(baseContentItem, 0L, c6107n5);
            if (objM8418i != enumC18475a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        BaseContentItem baseContentItem2 = c6107n5.f20604c;
        mediaEntity = c6107n5.f20603b;
        C6072i5 c6072i6 = c6107n5.f20602a;
        C8541r.m11034b(obj);
        baseContentItem = baseContentItem2;
        c6072i5 = c6072i6;
        objM8418i = obj;
        CollectionItemView collectionItemView2 = (CollectionItemView) objM8418i;
        if (collectionItemView2 != null) {
            return collectionItemView2;
        }
        Long persistentId = mediaEntity.getPersistentId();
        long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
        if (jLongValue == 0) {
            return null;
        }
        c6107n5.f20602a = null;
        c6107n5.f20603b = null;
        c6107n5.f20604c = null;
        c6107n5.f20607f = 2;
        Serializable serializableM8418i = c6072i5.m8418i(baseContentItem, jLongValue, c6107n5);
        return serializableM8418i == enumC18475a ? enumC18475a : serializableM8418i;
    }

    /* JADX INFO: renamed from: c */
    public static final void m8412c(C6072i5 c6072i5, InterfaceC21222a interfaceC21222a) {
        c6072i5.getClass();
        if (C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper())) {
            interfaceC21222a.invoke();
            return;
        }
        Handler handler = c6072i5.f20487m;
        if (handler != null) {
            handler.post(new RunnableC6065h5(interfaceC21222a, 0));
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m8413e(MediaEntity mediaEntity) {
        String id2 = mediaEntity.getId();
        if (id2 != null) {
            if (id2.length() <= 0) {
                id2 = null;
            }
            if (id2 != null) {
                return id2;
            }
        }
        return mediaEntity.getId();
    }

    /* JADX INFO: renamed from: d */
    public final void m8414d(MediaEntity mediaEntity) {
        Integer trackCount;
        int i10 = 3;
        if (!(mediaEntity instanceof Album)) {
            if (!(mediaEntity instanceof Playlist)) {
                if ((mediaEntity instanceof MusicVideo) && this.f20488n) {
                    m8424o(mediaEntity);
                    return;
                } else if ((mediaEntity instanceof Movie) && this.f20488n) {
                    m8424o(mediaEntity);
                    return;
                } else {
                    C12357a.f44236a.getClass();
                    m8421l(C12357a.m16313i(mediaEntity), false);
                    return;
                }
            }
            Playlist playlist = (Playlist) mediaEntity;
            C12357a.f44236a.getClass();
            boolean zM16319o = C12357a.m16319o(playlist);
            LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
            boolean z10 = libraryAttributes != null && libraryAttributes.getActionButtonState() == 2;
            LibraryAttributes libraryAttributes2 = playlist.getLibraryAttributes();
            boolean z11 = libraryAttributes2 != null && libraryAttributes2.getInMyLibrary();
            LibraryAttributes libraryAttributes3 = playlist.getLibraryAttributes();
            boolean z12 = libraryAttributes3 != null && libraryAttributes3.getActionButtonState() == 4;
            if (!zM16319o) {
                if (z10) {
                    i10 = 2;
                } else if (z11) {
                    i10 = 1;
                } else {
                    i10 = z12 ? 4 : 0;
                }
            }
            m8421l(i10, false);
            return;
        }
        Album album = (Album) mediaEntity;
        LibraryAttributes libraryAttributes4 = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes4 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes4 : null;
        int libraryItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0;
        int downloadedItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getDownloadedItemCount() : 0;
        Attributes attributes = album.getAttributes();
        int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
        LibraryAttributes libraryAttributes5 = album.getLibraryAttributes();
        boolean isDownloaded = libraryAttributes5 != null ? libraryAttributes5.getIsDownloaded() : false;
        LibraryAttributes libraryAttributes6 = album.getLibraryAttributes();
        boolean z13 = libraryAttributes6 != null && libraryAttributes6.getActionButtonState() == 2;
        LibraryAttributes libraryAttributes7 = album.getLibraryAttributes();
        boolean z14 = libraryAttributes7 != null && libraryAttributes7.getActionButtonState() == 4;
        boolean z15 = isDownloaded || (libraryItemCount > 0 && downloadedItemCount > 0 && libraryItemCount == downloadedItemCount && libraryItemCount < iIntValue);
        boolean z16 = isDownloaded || (downloadedItemCount > 0 && downloadedItemCount == iIntValue && libraryItemCount == iIntValue);
        C12357a.f44236a.getClass();
        boolean zM16314j = C12357a.m16314j(album, 0);
        boolean z17 = libraryItemCount > 0 && iIntValue > 0 && libraryItemCount < iIntValue;
        boolean z18 = libraryItemCount > 0 && iIntValue > 0 && libraryItemCount == iIntValue;
        LibraryAttributes libraryAttributes8 = album.getLibraryAttributes();
        boolean z19 = libraryAttributes8 != null && libraryAttributes8.getInMyLibrary();
        if (!z16 && !z15 && !zM16314j) {
            if (z13) {
                i10 = 2;
            } else if (z17 || z18 || z19) {
                i10 = 1;
            } else {
                i10 = z14 ? 4 : 0;
            }
        }
        m8421l(i10, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final MediaEntity m8415f() {
        return (MediaEntity) this.f20479e.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m8416g(C1040b c1040b) {
        MediaEntity mediaEntityM8415f = m8415f();
        if (mediaEntityM8415f == null) {
            return false;
        }
        Long collectionPersistentId = mediaEntityM8415f.getCollectionPersistentId();
        if (collectionPersistentId == null || collectionPersistentId.longValue() != 0) {
            long j10 = c1040b.f3294b;
            if (collectionPersistentId != null && j10 == collectionPersistentId.longValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m8417h(C1040b c1040b) {
        Long persistentId;
        MediaEntity mediaEntityM8415f = m8415f();
        if (mediaEntityM8415f == null) {
            return false;
        }
        long j10 = c1040b.f3294b;
        if (j10 != 0 && (persistentId = mediaEntityM8415f.getPersistentId()) != null && j10 == persistentId.longValue()) {
            return true;
        }
        String str = c1040b.f3293a;
        if (str == null) {
            return false;
        }
        if (!str.equals(mediaEntityM8415f.getId()) && !str.equals(mediaEntityM8415f.getId())) {
            LibraryAttributes libraryAttributes = mediaEntityM8415f.getLibraryAttributes();
            if (!str.equals(libraryAttributes != null ? libraryAttributes.getCloudId() : null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Serializable m8418i(BaseContentItem baseContentItem, long j10, AbstractC18775c abstractC18775c) {
        C6100m5 c6100m5;
        if (abstractC18775c instanceof C6100m5) {
            c6100m5 = (C6100m5) abstractC18775c;
            int i10 = c6100m5.f20583c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6100m5.f20583c = i10 - Integer.MIN_VALUE;
            } else {
                c6100m5 = new C6100m5(this, abstractC18775c);
            }
        } else {
            c6100m5 = new C6100m5(this, abstractC18775c);
        }
        Object objM32195c = c6100m5.f20581a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6100m5.f20583c;
        if (i11 == 0) {
            C8541r.m11034b(objM32195c);
            baseContentItem.setPersistentId(j10);
            AbstractC25927m<C10530b<CollectionItemView>> abstractC25927mM2327x = C1369o.m2327x(baseContentItem);
            C2996b0 c2996b0 = new C2996b0(baseContentItem, j10);
            c6100m5.f20583c = 1;
            objM32195c = C25772j.m32195c(abstractC25927mM2327x, c2996b0, c6100m5);
            if (objM32195c == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM32195c);
        }
        C10530b c10530b = (C10530b) objM32195c;
        if (c10530b != null) {
            if (c10530b.m15175b()) {
                c10530b = null;
            }
            if (c10530b != null) {
                return (CollectionItemView) c10530b.m15174a();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final void m8419j() {
        C6877d c6877d;
        String strM8413e;
        MediaEntity movie;
        MediaEntity mediaEntityM8415f = m8415f();
        if (mediaEntityM8415f == null || (c6877d = this.f20483i) == null || (strM8413e = m8413e(mediaEntityM8415f)) == null) {
            return;
        }
        if (mediaEntityM8415f instanceof Album) {
            movie = new Album(strM8413e);
        } else if (mediaEntityM8415f instanceof Playlist) {
            movie = new Playlist(strM8413e);
        } else if (mediaEntityM8415f instanceof MusicVideo) {
            movie = new MusicVideo(strM8413e);
        } else {
            movie = mediaEntityM8415f instanceof Movie ? new Movie(strM8413e) : new Song(strM8413e);
        }
        MediaApiQueryCmd mediaApiQueryCmdBuild = new MediaApiQueryCmd.Builder().forEntity(movie).withSources(C10075n.m14383q0(new Integer[]{1, 2})).withMergeStrategy(C10075n.m14383q0(new Integer[]{1, 2})).build();
        C4059J0 c4059j0 = this.f20485k;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        this.f20485k = C4101g.m6221c(c6877d, null, null, new b(mediaApiQueryCmdBuild, strM8413e, mediaEntityM8415f, this, null), 3);
    }

    /* JADX INFO: renamed from: k */
    public final void m8420k() {
        MediaEntity mediaEntityM8415f = m8415f();
        if (mediaEntityM8415f == null) {
            return;
        }
        m8422m(-1.0f);
        Attributes attributes = mediaEntityM8415f.getAttributes();
        if (attributes != null) {
            attributes.setDownloadProgress(Float.valueOf(-1.0f));
        }
        m8414d(mediaEntityM8415f);
    }

    /* JADX INFO: renamed from: l */
    public final void m8421l(int i10, boolean z10) {
        this.f20477c.setValue(Boolean.valueOf(z10 || i10 == 6));
        this.f20475a.mo31949f(i10);
    }

    /* JADX INFO: renamed from: m */
    public final void m8422m(float f10) {
        this.f20476b.mo31896o(f10);
    }

    /* JADX INFO: renamed from: n */
    public final void m8423n(boolean z10) {
        C6877d c6877d;
        MediaEntity mediaEntityM8415f = m8415f();
        if (mediaEntityM8415f == null || (c6877d = this.f20483i) == null) {
            return;
        }
        String strM8413e = m8413e(mediaEntityM8415f);
        C4059J0 c4059j0 = this.f20486l;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        this.f20486l = C4101g.m6221c(c6877d, null, null, new c(z10, strM8413e, this, null), 3);
    }

    /* JADX INFO: renamed from: o */
    public final void m8424o(MediaEntity mediaEntity) {
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        int i10 = 2;
        boolean z10 = libraryAttributes != null && libraryAttributes.getActionButtonState() == 2;
        boolean z11 = libraryAttributes != null && libraryAttributes.getActionButtonState() == 4;
        if (libraryAttributes != null && libraryAttributes.getIsDownloaded()) {
            i10 = 3;
        } else if (!z10) {
            if (libraryAttributes == null || !libraryAttributes.getInMyLibrary()) {
                i10 = z11 ? 4 : 0;
            } else {
                i10 = 1;
            }
        }
        m8421l(i10, false);
    }

    public final void onEventMainThread(AddDownloadStateButtonLoadingEvent e10) {
        C19981l.m26525g(e10, "e");
        if (m8417h(e10)) {
            m8421l(4, false);
        }
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadedEvent e10) {
        Attributes attributes;
        C19981l.m26525g(e10, "e");
        if (m8417h(e10)) {
            MediaEntity mediaEntityM8415f = m8415f();
            if (mediaEntityM8415f != null && (attributes = mediaEntityM8415f.getAttributes()) != null) {
                attributes.setDownloadProgress(Float.valueOf(-1.0f));
            }
            m8422m(-1.0f);
            m8421l(3, false);
        }
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadEvent e10) {
        C19981l.m26525g(e10, "e");
        if (m8417h(e10)) {
            m8421l(1, false);
        }
    }

    public final void onEventMainThread(AddDownloadStateButtonDownloadingEvent e10) {
        C19981l.m26525g(e10, "e");
        if (m8417h(e10)) {
            m8421l(2, false);
        }
    }

    public final void onEventMainThread(DownloadServiceProgressAvailableEvent e10) throws Throwable {
        MediaEntity mediaEntityM8415f;
        C19981l.m26525g(e10, "e");
        InterfaceC0870b<InterfaceC23302c, Boolean> interfaceC0870bM16328a = e10.m16328a();
        if (interfaceC0870bM16328a == null || (mediaEntityM8415f = m8415f()) == null) {
            return;
        }
        try {
            C6093l5 c6093l5 = this.f20480f;
            if (c6093l5 == null) {
                c6093l5 = new C6093l5(this);
                this.f20480f = c6093l5;
            }
            C12357a.f44236a.getClass();
            Long persistentId = mediaEntityM8415f.getPersistentId();
            interfaceC0870bM16328a.mo1534a(Boolean.valueOf(persistentId == null || persistentId.longValue() != 0), c6093l5);
        } catch (Exception e11) {
            e11.getMessage();
        }
    }
}
