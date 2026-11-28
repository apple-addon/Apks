package p180I9;

import ai.C8537n;
import ai.C8541r;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import bi.C10058J;
import bi.C10060L;
import bi.C10075n;
import bi.C10076o;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import ci.C10360c;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.C10492a;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.playlist.events.C10507a;
import com.apple.android.medialibrary.playlist.events.C10509c;
import com.apple.android.medialibrary.playlist.events.C10510d;
import com.apple.android.medialibrary.playlist.events.C10511e;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C15515P0;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p000A.C0001b;
import p035Bd.C0354c;
import p053C9.C0595k;
import p067D1.C0767v;
import p102Ee.C1074f;
import p139G9.C1606a;
import p139G9.C1607b;
import p139G9.C1610e;
import p139G9.C1611f;
import p139G9.C1612g;
import p139G9.C1624s;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p149Gj.C1711b;
import p149Gj.C1725p;
import p169Hj.EnumC2037c;
import p198J6.C2847q;
import p198J6.InterfaceC2836f;
import p201J9.InterfaceC2854a;
import p219K6.C3241b;
import p219K6.EnumC3240a;
import p222K9.C3249f;
import p222K9.C3250g;
import p222K9.C3251h;
import p222K9.C3252i;
import p222K9.C3253j;
import p222K9.EnumC3244a;
import p222K9.EnumC3245b;
import p270Mh.C3753g;
import p292Nj.AbstractC4089a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4060K;
import p292Nj.C4068O;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4108j0;
import p292Nj.C4111l;
import p292Nj.C4130u0;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p355Qj.InterfaceC4864g;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p487Xa.C7754c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;
import p660gk.AbstractC18808c;
import p793o8.C21136h;
import p803oi.InterfaceC21237p;
import p994zb.C25789q;

/* JADX INFO: renamed from: I9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2322d implements InterfaceC2854a {

    /* JADX INFO: renamed from: A */
    public long f7471A;

    /* JADX INFO: renamed from: B */
    public final int f7472B;

    /* JADX INFO: renamed from: a */
    public final InterfaceC4052G f7473a;

    /* JADX INFO: renamed from: b */
    public final long f7474b;

    /* JADX INFO: renamed from: c */
    public final boolean f7475c;

    /* JADX INFO: renamed from: d */
    public final boolean f7476d;

    /* JADX INFO: renamed from: e */
    public final MutableLiveData<C10512f> f7477e;

    /* JADX INFO: renamed from: f */
    public final C1074f f7478f;

    /* JADX INFO: renamed from: g */
    public final String f7479g;

    /* JADX INFO: renamed from: h */
    public final C2343y f7480h;

    /* JADX INFO: renamed from: i */
    public final C3253j f7481i;

    /* JADX INFO: renamed from: j */
    public final C4108j0 f7482j;

    /* JADX INFO: renamed from: k */
    public final ExecutorC7857b f7483k;

    /* JADX INFO: renamed from: l */
    public final C4108j0 f7484l;

    /* JADX INFO: renamed from: m */
    public final SVPlaylistSessionNative.SVPlaylistSessionSRef f7485m;

    /* JADX INFO: renamed from: n */
    public final AtomicBoolean f7486n;

    /* JADX INFO: renamed from: o */
    public final C6877d f7487o;

    /* JADX INFO: renamed from: p */
    public final C4677c f7488p;

    /* JADX INFO: renamed from: q */
    public C4059J0 f7489q;

    /* JADX INFO: renamed from: r */
    public C4059J0 f7490r;

    /* JADX INFO: renamed from: s */
    public C4059J0 f7491s;

    /* JADX INFO: renamed from: t */
    public AbstractC4089a f7492t;

    /* JADX INFO: renamed from: u */
    public InterfaceC4124r0 f7493u;

    /* JADX INFO: renamed from: v */
    public C4068O f7494v;

    /* JADX INFO: renamed from: w */
    public final AtomicReference<InterfaceC2854a.c> f7495w;

    /* JADX INFO: renamed from: x */
    public final C1612g f7496x;

    /* JADX INFO: renamed from: y */
    public int f7497y;

    /* JADX INFO: renamed from: z */
    public int f7498z;

    /* JADX INFO: renamed from: I9.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7499a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f7500b;

        static {
            int[] iArr = new int[InterfaceC2854a.b.values().length];
            try {
                iArr[InterfaceC2854a.b.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC2854a.b.EXISTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7499a = iArr;
            int[] iArr2 = new int[EnumC3244a.values().length];
            try {
                iArr2[EnumC3244a.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC3244a.QUERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC3244a.ADD.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC3244a.REFRESH.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC3244a.REORDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC3244a.TITLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            f7500b = iArr2;
        }
    }

    /* JADX INFO: renamed from: I9.d$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$release$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {774, 797}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f7501a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2322d.this.new b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0076, code lost:
        
            if (r7.mo6130L(r6) == r0) goto L37;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C4068O c4068o;
            C4059J0 c4059j0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f7501a;
            C2322d c2322d = C2322d.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4068O c4068o2 = c2322d.f7494v;
                if (c4068o2 != null && c4068o2.isActive() && (c4068o = c2322d.f7494v) != null) {
                    this.f7501a = 1;
                    if (c4068o.mo6130L(this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                c2322d.f7481i.m5105a();
                C2343y c2343y = c2322d.f7480h;
                c2343y.getClass();
                c2343y.f7627a = new C3251h(null, null, null, 63);
                c4059j0 = c2322d.f7491s;
                if (c4059j0 != null) {
                    c4059j0.mo6132a(null);
                }
                C1612g c1612g = c2322d.f7496x;
                c1612g.f5197b.clear();
                c1612g.f5198c.clear();
                C1624s c1624s = c1612g.f5199d;
                c1624s.f5259b.set(null);
                c1624s.f5260c.set(null);
                C4054H.m6145d(c2322d.f7487o, null);
                return Unit.f64582a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            String str = c2322d.f7479g;
            String str2 = c2322d.f7479g;
            c2322d.f7485m.deallocate();
            c2322d.f7485m.setNull();
            c2322d.f7481i.m5105a();
            C2343y c2343y2 = c2322d.f7480h;
            c2343y2.getClass();
            c2343y2.f7627a = new C3251h(null, null, null, 63);
            c4059j0 = c2322d.f7491s;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            C1612g c1612g2 = c2322d.f7496x;
            c1612g2.f5197b.clear();
            c1612g2.f5198c.clear();
            C1624s c1624s2 = c1612g2.f5199d;
            c1624s2.f5259b.set(null);
            c1624s2.f5260c.set(null);
            C4054H.m6145d(c2322d.f7487o, null);
            return Unit.f64582a;
            String str3 = c2322d.f7479g;
            C2847q.f9330o = true;
            if (!c2322d.m3673T()) {
                C2322d.m3661V("release");
            } else if (!c2322d.f7485m.isNull()) {
                c2322d.f7485m.get().cancel();
                C4059J0 c4059j1 = c2322d.f7491s;
                if (c4059j1 != null) {
                    c4059j1.isActive();
                }
                C4059J0 c4059j2 = c2322d.f7491s;
                if (c4059j2 != null && c4059j2.isActive()) {
                    C4059J0 c4059j3 = c2322d.f7491s;
                    if (c4059j3 != null) {
                        c4059j3.mo6132a(null);
                    }
                    C4059J0 c4059j4 = c2322d.f7491s;
                    if (c4059j4 != null) {
                        this.f7501a = 2;
                    }
                    String str4 = c2322d.f7479g;
                }
                String str5 = c2322d.f7479g;
                c2322d.f7485m.deallocate();
                c2322d.f7485m.setNull();
            }
            c2322d.f7481i.m5105a();
            C2343y c2343y3 = c2322d.f7480h;
            c2343y3.getClass();
            c2343y3.f7627a = new C3251h(null, null, null, 63);
            c4059j0 = c2322d.f7491s;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            C1612g c1612g3 = c2322d.f7496x;
            c1612g3.f5197b.clear();
            c1612g3.f5198c.clear();
            C1624s c1624s3 = c1612g3.f5199d;
            c1624s3.f5259b.set(null);
            c1624s3.f5260c.set(null);
            C4054H.m6145d(c2322d.f7487o, null);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: I9.d$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$removeContainer$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {C13449BR.subtitleVisibility}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C2322d f7503a;

        /* JADX INFO: renamed from: b */
        public int f7504b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaApiResponse f7506d;

        /* JADX INFO: renamed from: I9.d$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$removeContainer$1$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2322d f7507a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MediaApiResponse f7508b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2322d c2322d, MediaApiResponse mediaApiResponse, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f7507a = c2322d;
                this.f7508b = mediaApiResponse;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f7507a, this.f7508b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((a) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:116:0x014c A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:24:0x0059  */
            /* JADX WARN: Code duplicated, block: B:43:0x0090  */
            /* JADX WARN: Code duplicated, block: B:48:0x009f A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
            /* JADX WARN: Code duplicated, block: B:61:0x00c5  */
            /* JADX WARN: Code duplicated, block: B:63:0x00cb  */
            /* JADX WARN: Code duplicated, block: B:66:0x00da  */
            /* JADX WARN: Code duplicated, block: B:68:0x00dd  */
            /* JADX WARN: Code duplicated, block: B:69:0x00e3  */
            /* JADX WARN: Code duplicated, block: B:71:0x00e6  */
            /* JADX WARN: Code duplicated, block: B:72:0x00ec  */
            /* JADX WARN: Code duplicated, block: B:75:0x00f7  */
            /* JADX WARN: Code duplicated, block: B:89:0x0127 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:90:0x0129  */
            /* JADX WARN: Code duplicated, block: B:92:0x012c  */
            /* JADX WARN: Code duplicated, block: B:94:0x0138  */
            /* JADX WARN: Code duplicated, block: B:98:0x0147 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:99:0x0149  */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                String universalCloudLibraryId;
                Map<String, Relationship> relationships;
                MediaEntity[] entities;
                Integer numValueOf;
                Integer numValueOf2;
                int length;
                String id2;
                Relationship relationship;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                C2322d c2322d = this.f7507a;
                C3253j c3253j = c2322d.f7481i;
                c3253j.getClass();
                MediaApiResponse mediaApiResponse = this.f7508b;
                C19981l.m26525g(mediaApiResponse, "mediaApiResponse");
                AbstractC10525l svQueryResults = mediaApiResponse.getSvQueryResults();
                long[] jArrM15160b = svQueryResults != null ? svQueryResults.m15160b() : null;
                long[] jArrM15163i = svQueryResults != null ? svQueryResults.m15163i() : null;
                MediaEntity[] data = mediaApiResponse.getData();
                C1074f c1074f = c3253j.f10853a;
                if (data != null && data.length != 0) {
                    MediaEntity[] data2 = mediaApiResponse.getData();
                    C19981l.m26522d(data2);
                    int i10 = 0;
                    MediaEntity mediaEntity = data2[0];
                    String id3 = mediaEntity != null ? mediaEntity.getId() : null;
                    if (id3 == null || id3.length() == 0) {
                        if (mediaEntity != null) {
                            universalCloudLibraryId = mediaEntity.getUniversalCloudLibraryId();
                        } else {
                            universalCloudLibraryId = null;
                        }
                    } else if (mediaEntity != null) {
                        universalCloudLibraryId = mediaEntity.getId();
                    } else {
                        universalCloudLibraryId = null;
                    }
                    if (universalCloudLibraryId != null && !C1708A.m2860Q(universalCloudLibraryId)) {
                        boolean z10 = mediaEntity instanceof Playlist;
                        if (z10) {
                            if (C19981l.m26521c(jArrM15160b != null ? Integer.valueOf(jArrM15160b.length) : null, jArrM15163i != null ? Integer.valueOf(jArrM15163i.length) : null)) {
                                if (mediaEntity instanceof LibraryPlaylist) {
                                    if (z10) {
                                        relationships = mediaEntity.getRelationships();
                                        if (relationships != null) {
                                            entities = null;
                                        } else {
                                            entities = null;
                                        }
                                        if (entities != null) {
                                            numValueOf = Integer.valueOf(entities.length);
                                        } else {
                                            numValueOf = null;
                                        }
                                        if (jArrM15160b != null) {
                                            numValueOf2 = Integer.valueOf(jArrM15160b.length);
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        if (C19981l.m26521c(numValueOf, numValueOf2)) {
                                            if (entities != null) {
                                                length = entities.length;
                                                while (i10 < length) {
                                                    id2 = entities[i10].getId();
                                                    if (!TextUtils.isEmpty(id2)) {
                                                        if (c1074f != null) {
                                                            C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                        }
                                                    } else if (c1074f != null) {
                                                        C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                    i10++;
                                                }
                                            }
                                        } else if (entities != null) {
                                            length = entities.length;
                                            while (i10 < length) {
                                                id2 = entities[i10].getId();
                                                if (!TextUtils.isEmpty(id2)) {
                                                    if (c1074f != null) {
                                                        C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                } else if (c1074f != null) {
                                                    C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                }
                                                i10++;
                                            }
                                        }
                                    } else {
                                        relationships = mediaEntity.getRelationships();
                                        if (relationships != null) {
                                            entities = null;
                                        } else {
                                            entities = null;
                                        }
                                        if (entities != null) {
                                            numValueOf = Integer.valueOf(entities.length);
                                        } else {
                                            numValueOf = null;
                                        }
                                        if (jArrM15160b != null) {
                                            numValueOf2 = Integer.valueOf(jArrM15160b.length);
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        if (C19981l.m26521c(numValueOf, numValueOf2)) {
                                            if (entities != null) {
                                                length = entities.length;
                                                while (i10 < length) {
                                                    id2 = entities[i10].getId();
                                                    if (!TextUtils.isEmpty(id2)) {
                                                        if (c1074f != null) {
                                                            C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                        }
                                                    } else if (c1074f != null) {
                                                        C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                    i10++;
                                                }
                                            }
                                        } else if (entities != null) {
                                            length = entities.length;
                                            while (i10 < length) {
                                                id2 = entities[i10].getId();
                                                if (!TextUtils.isEmpty(id2)) {
                                                    if (c1074f != null) {
                                                        C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                } else if (c1074f != null) {
                                                    C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                }
                                                i10++;
                                            }
                                        }
                                    }
                                    c3253j.f10856d.remove(universalCloudLibraryId);
                                } else {
                                    if (z10) {
                                        relationships = mediaEntity.getRelationships();
                                        if (relationships != null) {
                                            entities = null;
                                        } else {
                                            entities = null;
                                        }
                                        if (entities != null) {
                                            numValueOf = Integer.valueOf(entities.length);
                                        } else {
                                            numValueOf = null;
                                        }
                                        if (jArrM15160b != null) {
                                            numValueOf2 = Integer.valueOf(jArrM15160b.length);
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        if (C19981l.m26521c(numValueOf, numValueOf2)) {
                                            if (entities != null) {
                                                length = entities.length;
                                                while (i10 < length) {
                                                    id2 = entities[i10].getId();
                                                    if (!TextUtils.isEmpty(id2)) {
                                                        if (c1074f != null) {
                                                            C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                        }
                                                    } else if (c1074f != null) {
                                                        C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                    i10++;
                                                }
                                            }
                                        } else if (entities != null) {
                                            length = entities.length;
                                            while (i10 < length) {
                                                id2 = entities[i10].getId();
                                                if (!TextUtils.isEmpty(id2)) {
                                                    if (c1074f != null) {
                                                        C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                } else if (c1074f != null) {
                                                    C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                }
                                                i10++;
                                            }
                                        }
                                    } else {
                                        relationships = mediaEntity.getRelationships();
                                        if (relationships != null) {
                                            entities = null;
                                        } else {
                                            entities = null;
                                        }
                                        if (entities != null) {
                                            numValueOf = Integer.valueOf(entities.length);
                                        } else {
                                            numValueOf = null;
                                        }
                                        if (jArrM15160b != null) {
                                            numValueOf2 = Integer.valueOf(jArrM15160b.length);
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        if (C19981l.m26521c(numValueOf, numValueOf2)) {
                                            if (entities != null) {
                                                length = entities.length;
                                                while (i10 < length) {
                                                    id2 = entities[i10].getId();
                                                    if (!TextUtils.isEmpty(id2)) {
                                                        if (c1074f != null) {
                                                            C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                        }
                                                    } else if (c1074f != null) {
                                                        C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                    i10++;
                                                }
                                            }
                                        } else if (entities != null) {
                                            length = entities.length;
                                            while (i10 < length) {
                                                id2 = entities[i10].getId();
                                                if (!TextUtils.isEmpty(id2)) {
                                                    if (c1074f != null) {
                                                        C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                } else if (c1074f != null) {
                                                    C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                }
                                                i10++;
                                            }
                                        }
                                    }
                                    c3253j.f10856d.remove(universalCloudLibraryId);
                                }
                            } else if (c1074f != null) {
                                C1074f.m1792b(c1074f, "Ids and Pids are not the same size", null, 14);
                            }
                        } else if ((mediaEntity instanceof LibraryPlaylist) || jArrM15163i != null) {
                            if (z10 || (mediaEntity instanceof Album)) {
                                relationships = mediaEntity.getRelationships();
                                if (relationships != null || (relationship = relationships.get("tracks")) == null) {
                                    entities = null;
                                } else {
                                    entities = relationship.getEntities();
                                }
                                if (entities != null) {
                                    numValueOf = Integer.valueOf(entities.length);
                                } else {
                                    numValueOf = null;
                                }
                                if (jArrM15160b != null) {
                                    numValueOf2 = Integer.valueOf(jArrM15160b.length);
                                } else {
                                    numValueOf2 = null;
                                }
                                if (C19981l.m26521c(numValueOf, numValueOf2) || (mediaEntity instanceof Playlist)) {
                                    if (entities != null) {
                                        length = entities.length;
                                        while (i10 < length) {
                                            id2 = entities[i10].getId();
                                            if (!TextUtils.isEmpty(id2) && !C19981l.m26521c(id2, "0")) {
                                                c3253j.m5109e(String.valueOf(id2), universalCloudLibraryId);
                                            } else if (c1074f != null) {
                                                C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                            }
                                            i10++;
                                        }
                                    }
                                } else if (jArrM15160b != null) {
                                    int length2 = jArrM15160b.length;
                                    while (i10 < length2) {
                                        long j10 = jArrM15160b[i10];
                                        if (!TextUtils.isEmpty(String.valueOf(j10)) && !C19981l.m26521c(String.valueOf(j10), "0")) {
                                            c3253j.m5109e(String.valueOf(j10), universalCloudLibraryId);
                                        } else if (c1074f != null) {
                                            C1074f.m1792b(c1074f, "Id cannot be 0 or empty in an playlist ", null, 14);
                                        }
                                        i10++;
                                    }
                                }
                            } else if (jArrM15160b == null || jArrM15160b.length != 0) {
                                if (jArrM15160b != null) {
                                    int length3 = jArrM15160b.length;
                                    while (i10 < length3) {
                                        c3253j.m5109e(String.valueOf(jArrM15160b[i10]), universalCloudLibraryId);
                                        i10++;
                                    }
                                }
                            } else if (c1074f != null) {
                                C1074f.m1792b(c1074f, "ids cannot be 0  zero from query results", null, 14);
                            }
                            c3253j.f10856d.remove(universalCloudLibraryId);
                        } else if (c1074f != null) {
                            C1074f.m1792b(c1074f, "persistentIds are null", null, 14);
                        }
                    } else if (c1074f != null) {
                        C1074f.m1792b(c1074f, "containerId cannot be 0", null, 14);
                    }
                } else if (c1074f != null) {
                    C1074f.m1792b(c1074f, "removeContainer mediaresponse is null or empty", null, 14);
                }
                c2322d.m3676Z();
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MediaApiResponse mediaApiResponse, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f7506d = mediaApiResponse;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2322d.this.new c(this.f7506d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C2322d c2322d;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f7504b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C2322d c2322d2 = C2322d.this;
                C6877d c6877d = c2322d2.f7487o;
                MediaApiResponse mediaApiResponse = this.f7506d;
                a aVar = new a(c2322d2, mediaApiResponse, null);
                this.f7503a = c2322d2;
                this.f7504b = 1;
                Object objLoadAll = mediaApiResponse.loadAll(c6877d, aVar, this);
                if (objLoadAll == enumC18475a) {
                    return enumC18475a;
                }
                obj = objLoadAll;
                c2322d = c2322d2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2322d = this.f7503a;
                C8541r.m11034b(obj);
            }
            c2322d.f7493u = (InterfaceC4124r0) obj;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: I9.d$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$removeItem$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f7510b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f7511c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MediaEntity mediaEntity, MediaEntity mediaEntity2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f7510b = mediaEntity;
            this.f7511c = mediaEntity2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2322d.this.new d(this.f7510b, this.f7511c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x003e  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String universalCloudLibraryId;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            List<MediaEntity> listM568l = C0354c.m568l(this.f7510b);
            C2322d c2322d = C2322d.this;
            c2322d.getClass();
            listM568l.size();
            Thread.currentThread().getName();
            if (!listM568l.isEmpty()) {
                MediaEntity mediaEntity = this.f7511c;
                String id2 = mediaEntity != null ? mediaEntity.getId() : null;
                if (id2 == null || id2.length() == 0) {
                    if (mediaEntity != null) {
                        universalCloudLibraryId = mediaEntity.getUniversalCloudLibraryId();
                    } else {
                        universalCloudLibraryId = null;
                    }
                } else if (mediaEntity != null) {
                    universalCloudLibraryId = mediaEntity.getId();
                } else {
                    universalCloudLibraryId = null;
                }
                for (MediaEntity mediaEntity2 : listM568l) {
                    if (mediaEntity2.getId() != null) {
                        String id3 = universalCloudLibraryId == null ? mediaEntity2.getId() : universalCloudLibraryId;
                        if (id3 != null) {
                            C3253j c3253j = c2322d.f7481i;
                            c3253j.getClass();
                            String id4 = mediaEntity2.getId();
                            if (id4 != null) {
                                c3253j.m5109e(id4, id3);
                            } else {
                                C1074f c1074f = c3253j.f10853a;
                                if (c1074f != null) {
                                    C1074f.m1792b(c1074f, "Id cannot be null when removing to selection", null, 14);
                                }
                            }
                        }
                    } else {
                        C1074f.m1792b(c2322d.f7478f, "Id cannot be null in removeEntities", null, 14);
                    }
                }
                c2322d.m3676Z();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: I9.d$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {752}, m24906m = "save")
    public static final class e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f7512a;

        /* JADX INFO: renamed from: c */
        public int f7514c;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f7512a = obj;
            this.f7514c |= Integer.MIN_VALUE;
            return C2322d.this.mo3699x(this);
        }
    }

    /* JADX INFO: renamed from: I9.d$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$save$2", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {680, 682, 684, 686, 705, 718}, m24906m = "invokeSuspend")
    public static final class f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C10516c>, Object> {

        /* JADX INFO: renamed from: a */
        public C10516c f7515a;

        /* JADX INFO: renamed from: b */
        public ArrayList f7516b;

        /* JADX INFO: renamed from: c */
        public int f7517c;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2322d.this.new f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C10516c> continuation) {
            return ((f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:104:0x01f1 A[Catch: Exception -> 0x0035, TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:106:0x01f5 A[Catch: Exception -> 0x0035, TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:107:0x01fa  */
        /* JADX WARN: Code duplicated, block: B:110:0x01ff  */
        /* JADX WARN: Code duplicated, block: B:111:0x0200  */
        /* JADX WARN: Code duplicated, block: B:114:0x0205 A[Catch: Exception -> 0x0035, TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:115:0x0208 A[Catch: Exception -> 0x0035, TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:129:0x0264  */
        /* JADX WARN: Code duplicated, block: B:40:0x008d A[Catch: Exception -> 0x0035, PHI: r3
          0x008d: PHI (r3v11 com.apple.android.medialibrary.results.c) = 
          (r3v41 com.apple.android.medialibrary.results.c)
          (r3v42 com.apple.android.medialibrary.results.c)
          (r3v43 com.apple.android.medialibrary.results.c)
         binds: [B:36:0x007f, B:38:0x0089, B:28:0x0047] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0093 A[Catch: Exception -> 0x0035, TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:44:0x009e  */
        /* JADX WARN: Code duplicated, block: B:45:0x00a0 A[Catch: Exception -> 0x0035, PHI: r3
          0x00a0: PHI (r3v13 com.apple.android.medialibrary.results.c) = 
          (r3v38 com.apple.android.medialibrary.results.c)
          (r3v39 com.apple.android.medialibrary.results.c)
          (r3v40 com.apple.android.medialibrary.results.c)
         binds: [B:41:0x0091, B:43:0x009c, B:25:0x0041] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:47:0x00a6 A[Catch: Exception -> 0x0035, TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:50:0x00b3 A[Catch: Exception -> 0x0035, PHI: r3
          0x00b3: PHI (r3v15 com.apple.android.medialibrary.results.c) = 
          (r3v35 com.apple.android.medialibrary.results.c)
          (r3v36 com.apple.android.medialibrary.results.c)
          (r3v37 com.apple.android.medialibrary.results.c)
         binds: [B:46:0x00a4, B:48:0x00af, B:22:0x003a] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:52:0x00b9 A[Catch: Exception -> 0x0035, TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:54:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:55:0x00c6 A[Catch: Exception -> 0x0035, PHI: r3
          0x00c6: PHI (r3v17 com.apple.android.medialibrary.results.c) = 
          (r3v32 com.apple.android.medialibrary.results.c)
          (r3v33 com.apple.android.medialibrary.results.c)
          (r3v34 com.apple.android.medialibrary.results.c)
         binds: [B:51:0x00b7, B:53:0x00c2, B:17:0x0030] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {Exception -> 0x0035, blocks: (B:102:0x01de, B:104:0x01f1, B:106:0x01f5, B:108:0x01fb, B:112:0x0201, B:114:0x0205, B:116:0x020a, B:115:0x0208, B:117:0x020d, B:17:0x0030, B:55:0x00c6, B:22:0x003a, B:50:0x00b3, B:52:0x00b9, B:25:0x0041, B:45:0x00a0, B:47:0x00a6, B:28:0x0047, B:40:0x008d, B:42:0x0093, B:35:0x007d, B:37:0x0081), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:58:0x00e2 A[Catch: Exception -> 0x002a, TryCatch #3 {Exception -> 0x002a, blocks: (B:12:0x0025, B:66:0x0105, B:68:0x0109, B:71:0x010f, B:73:0x012c, B:75:0x0139, B:83:0x0151, B:85:0x015a, B:87:0x0162, B:98:0x01a6, B:99:0x01c2, B:56:0x00dc, B:58:0x00e2, B:60:0x00e8, B:61:0x00ed, B:63:0x00f8), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:63:0x00f8 A[Catch: Exception -> 0x002a, TryCatch #3 {Exception -> 0x002a, blocks: (B:12:0x0025, B:66:0x0105, B:68:0x0109, B:71:0x010f, B:73:0x012c, B:75:0x0139, B:83:0x0151, B:85:0x015a, B:87:0x0162, B:98:0x01a6, B:99:0x01c2, B:56:0x00dc, B:58:0x00e2, B:60:0x00e8, B:61:0x00ed, B:63:0x00f8), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0103  */
        /* JADX WARN: Code duplicated, block: B:66:0x0105 A[Catch: Exception -> 0x002a, PHI: r3 r11
          0x0105: PHI (r3v20 com.apple.android.medialibrary.results.c) = (r3v28 com.apple.android.medialibrary.results.c), (r3v29 com.apple.android.medialibrary.results.c) binds: [B:64:0x0101, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]
          0x0105: PHI (r11v59 java.lang.Object) = (r11v46 java.lang.Object), (r11v0 java.lang.Object) binds: [B:64:0x0101, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {Exception -> 0x002a, blocks: (B:12:0x0025, B:66:0x0105, B:68:0x0109, B:71:0x010f, B:73:0x012c, B:75:0x0139, B:83:0x0151, B:85:0x015a, B:87:0x0162, B:98:0x01a6, B:99:0x01c2, B:56:0x00dc, B:58:0x00e2, B:60:0x00e8, B:61:0x00ed, B:63:0x00f8), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:67:0x0108  */
        /* JADX WARN: Code duplicated, block: B:70:0x010d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:75:0x0139 A[Catch: Exception -> 0x002a, TRY_LEAVE, TryCatch #3 {Exception -> 0x002a, blocks: (B:12:0x0025, B:66:0x0105, B:68:0x0109, B:71:0x010f, B:73:0x012c, B:75:0x0139, B:83:0x0151, B:85:0x015a, B:87:0x0162, B:98:0x01a6, B:99:0x01c2, B:56:0x00dc, B:58:0x00e2, B:60:0x00e8, B:61:0x00ed, B:63:0x00f8), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0142 A[Catch: Exception -> 0x014f, TRY_LEAVE, TryCatch #1 {Exception -> 0x014f, blocks: (B:76:0x013c, B:78:0x0142), top: B:134:0x013c }] */
        /* JADX WARN: Code duplicated, block: B:83:0x0151 A[Catch: Exception -> 0x002a, TRY_ENTER, TryCatch #3 {Exception -> 0x002a, blocks: (B:12:0x0025, B:66:0x0105, B:68:0x0109, B:71:0x010f, B:73:0x012c, B:75:0x0139, B:83:0x0151, B:85:0x015a, B:87:0x0162, B:98:0x01a6, B:99:0x01c2, B:56:0x00dc, B:58:0x00e2, B:60:0x00e8, B:61:0x00ed, B:63:0x00f8), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:85:0x015a A[Catch: Exception -> 0x002a, TRY_LEAVE, TryCatch #3 {Exception -> 0x002a, blocks: (B:12:0x0025, B:66:0x0105, B:68:0x0109, B:71:0x010f, B:73:0x012c, B:75:0x0139, B:83:0x0151, B:85:0x015a, B:87:0x0162, B:98:0x01a6, B:99:0x01c2, B:56:0x00dc, B:58:0x00e2, B:60:0x00e8, B:61:0x00ed, B:63:0x00f8), top: B:138:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:90:0x0170  */
        /* JADX WARN: Code duplicated, block: B:98:0x01a6 A[Catch: Exception -> 0x002a, TRY_ENTER, TryCatch #3 {Exception -> 0x002a, blocks: (B:12:0x0025, B:66:0x0105, B:68:0x0109, B:71:0x010f, B:73:0x012c, B:75:0x0139, B:83:0x0151, B:85:0x015a, B:87:0x0162, B:98:0x01a6, B:99:0x01c2, B:56:0x00dc, B:58:0x00e2, B:60:0x00e8, B:61:0x00ed, B:63:0x00f8), top: B:138:0x000c }] */
        /* JADX WARN: Instruction removed from duplicated block: B:98:0x01a6, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v2 */
        /* JADX WARN: Type inference failed for: r10v29 */
        /* JADX WARN: Type inference failed for: r10v34 */
        /* JADX WARN: Type inference failed for: r10v35 */
        /* JADX WARN: Type inference failed for: r10v37 */
        /* JADX WARN: Type inference failed for: r10v40, types: [com.apple.android.medialibrary.results.c] */
        /* JADX WARN: Type inference failed for: r10v42 */
        /* JADX WARN: Type inference failed for: r10v43 */
        /* JADX WARN: Type inference failed for: r10v44 */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r3v0, types: [int] */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v19, types: [com.apple.android.medialibrary.results.c] */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v24 */
        /* JADX WARN: Type inference failed for: r3v25 */
        /* JADX WARN: Type inference failed for: r3v26 */
        /* JADX WARN: Type inference failed for: r3v27 */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v30 */
        /* JADX WARN: Type inference failed for: r3v31 */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v5 */
        /* JADX WARN: Type inference failed for: r3v6, types: [com.apple.android.medialibrary.results.c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v7, types: [com.apple.android.medialibrary.results.c] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ?? r10;
            ?? c10516c;
            ?? r11;
            SVMediaError sVMediaError;
            SVMediaError.EnumC10513a enumC10513aCode;
            InterfaceC2854a.c cVar;
            C10516c c10516c2;
            AbstractC4089a abstractC4089a;
            C10516c c10516c3;
            InterfaceC4124r0 interfaceC4124r0;
            C10516c c10516c4;
            C4059J0 c4059j0;
            C10516c c10516c5;
            String strMo3680d;
            String str;
            ArrayList arrayList;
            MediaLibrary mediaLibraryM15114d0;
            ArrayList arrayList2;
            C10516c c10516c6;
            C10516c c10516c7;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            ?? r12 = this.f7517c;
            boolean z10 = true;
            C2322d c2322d = C2322d.this;
            try {
                try {
                    switch (r12) {
                        case 0:
                            C8541r.m11034b(obj);
                            C10516c c10516c8 = new C10516c(new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
                            String str2 = c2322d.f7479g;
                            AtomicReference<InterfaceC2854a.c> atomicReference = c2322d.f7495w;
                            c2322d.mo3680d();
                            Objects.toString(atomicReference);
                            if (c2322d.f7495w.get() == InterfaceC2854a.c.IDLE && !c2322d.f7485m.isNull()) {
                                c2322d.f7495w.set(InterfaceC2854a.c.SAVING);
                                C4059J0 c4059j1 = c2322d.f7490r;
                                c10516c2 = c10516c8;
                                if (c4059j1 == null) {
                                    String str3 = c2322d.f7479g;
                                    abstractC4089a = c2322d.f7492t;
                                    c10516c3 = c10516c2;
                                    if (abstractC4089a != null) {
                                        String str4 = c2322d.f7479g;
                                        interfaceC4124r0 = c2322d.f7493u;
                                        c10516c4 = c10516c3;
                                        if (interfaceC4124r0 != null) {
                                            String str5 = c2322d.f7479g;
                                            c4059j0 = c2322d.f7491s;
                                            c10516c5 = c10516c4;
                                            if (c4059j0 != null) {
                                                String str6 = c2322d.f7479g;
                                                C4054H.m6148g(c2322d.f7473a);
                                                C4130u0.m6269m(c2322d.f7483k);
                                                C4130u0.m6269m(c2322d.f7484l);
                                                C4130u0.m6269m(c2322d.f7482j);
                                                strMo3680d = c2322d.mo3680d();
                                                if (strMo3680d != null) {
                                                    c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                }
                                                Thread.currentThread().getName();
                                                if (!c2322d.f7476d) {
                                                    str = null;
                                                    r12 = c10516c5;
                                                    if (!c2322d.f7476d) {
                                                    }
                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                    if (str == null) {
                                                        C2322d.m3658O(c2322d, arrayList);
                                                        if (c2322d.m3673T()) {
                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r0 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r0, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str7 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference2 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference2.set(cVar);
                                                            }
                                                            Unit unit = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                    } else {
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r1 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r1, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str8 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference3 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference3.set(cVar);
                                                            }
                                                            Unit unit2 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                    }
                                                    break;
                                                } else {
                                                    this.f7515a = c10516c5;
                                                    this.f7517c = 5;
                                                    obj = C2322d.m3657N(c2322d, this);
                                                    c10516c6 = c10516c5;
                                                    if (obj != enumC18475a) {
                                                        str = (String) obj;
                                                        r12 = c10516c6;
                                                        if (!c2322d.f7476d) {
                                                        }
                                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                        if (str == null) {
                                                            C2322d.m3658O(c2322d, arrayList);
                                                            if (c2322d.m3673T()) {
                                                                c2322d.f7485m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r2 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r2, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str9 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference4 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference4.set(cVar);
                                                                }
                                                                Unit unit3 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                        } else {
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r3 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r3, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str10 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference5 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference5.set(cVar);
                                                                }
                                                                Unit unit4 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                        }
                                                        break;
                                                    }
                                                }
                                            } else {
                                                this.f7515a = c10516c4;
                                                this.f7517c = 4;
                                                c10516c5 = c10516c4;
                                                if (c4059j0.mo6130L(this) != enumC18475a) {
                                                    String str11 = c2322d.f7479g;
                                                    C4054H.m6148g(c2322d.f7473a);
                                                    C4130u0.m6269m(c2322d.f7483k);
                                                    C4130u0.m6269m(c2322d.f7484l);
                                                    C4130u0.m6269m(c2322d.f7482j);
                                                    strMo3680d = c2322d.mo3680d();
                                                    if (strMo3680d != null) {
                                                        c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                    }
                                                    Thread.currentThread().getName();
                                                    if (!c2322d.f7476d) {
                                                        str = null;
                                                        r12 = c10516c5;
                                                        if (!c2322d.f7476d) {
                                                        }
                                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                        if (str == null) {
                                                            C2322d.m3658O(c2322d, arrayList);
                                                            if (c2322d.m3673T()) {
                                                                c2322d.f7485m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r4 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r4, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str12 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference6 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference6.set(cVar);
                                                                }
                                                                Unit unit5 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                        } else {
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r5 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r5, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str13 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference7 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference7.set(cVar);
                                                                }
                                                                Unit unit6 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                        }
                                                        break;
                                                    } else {
                                                        this.f7515a = c10516c5;
                                                        this.f7517c = 5;
                                                        obj = C2322d.m3657N(c2322d, this);
                                                        c10516c6 = c10516c5;
                                                        if (obj != enumC18475a) {
                                                            str = (String) obj;
                                                            r12 = c10516c6;
                                                            if (!c2322d.f7476d) {
                                                            }
                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                            if (str == null) {
                                                                C2322d.m3658O(c2322d, arrayList);
                                                                if (c2322d.m3673T()) {
                                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r6 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r6, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str14 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference8 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference8.set(cVar);
                                                                    }
                                                                    Unit unit7 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r7 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r7, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str15 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference9 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference9.set(cVar);
                                                                    }
                                                                    Unit unit8 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            this.f7515a = c10516c3;
                                            this.f7517c = 3;
                                            c10516c4 = c10516c3;
                                            if (interfaceC4124r0.mo6130L(this) != enumC18475a) {
                                                String str16 = c2322d.f7479g;
                                                c4059j0 = c2322d.f7491s;
                                                c10516c5 = c10516c4;
                                                if (c4059j0 != null) {
                                                    String str17 = c2322d.f7479g;
                                                    C4054H.m6148g(c2322d.f7473a);
                                                    C4130u0.m6269m(c2322d.f7483k);
                                                    C4130u0.m6269m(c2322d.f7484l);
                                                    C4130u0.m6269m(c2322d.f7482j);
                                                    strMo3680d = c2322d.mo3680d();
                                                    if (strMo3680d != null) {
                                                        c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                    }
                                                    Thread.currentThread().getName();
                                                    if (!c2322d.f7476d) {
                                                        str = null;
                                                        r12 = c10516c5;
                                                        if (!c2322d.f7476d) {
                                                        }
                                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                        if (str == null) {
                                                            C2322d.m3658O(c2322d, arrayList);
                                                            if (c2322d.m3673T()) {
                                                                c2322d.f7485m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r8 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r8, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str18 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference10 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference10.set(cVar);
                                                                }
                                                                Unit unit9 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                        } else {
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r9 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r9, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str19 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference11 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference11.set(cVar);
                                                                }
                                                                Unit unit10 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                        }
                                                        break;
                                                    } else {
                                                        this.f7515a = c10516c5;
                                                        this.f7517c = 5;
                                                        obj = C2322d.m3657N(c2322d, this);
                                                        c10516c6 = c10516c5;
                                                        if (obj != enumC18475a) {
                                                            str = (String) obj;
                                                            r12 = c10516c6;
                                                            if (!c2322d.f7476d) {
                                                            }
                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                            if (str == null) {
                                                                C2322d.m3658O(c2322d, arrayList);
                                                                if (c2322d.m3673T()) {
                                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r10 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r10, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str110 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference12 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference12.set(cVar);
                                                                    }
                                                                    Unit unit11 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r11 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r11, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str111 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference13 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference13.set(cVar);
                                                                    }
                                                                    Unit unit12 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    this.f7515a = c10516c4;
                                                    this.f7517c = 4;
                                                    c10516c5 = c10516c4;
                                                    if (c4059j0.mo6130L(this) != enumC18475a) {
                                                        String str112 = c2322d.f7479g;
                                                        C4054H.m6148g(c2322d.f7473a);
                                                        C4130u0.m6269m(c2322d.f7483k);
                                                        C4130u0.m6269m(c2322d.f7484l);
                                                        C4130u0.m6269m(c2322d.f7482j);
                                                        strMo3680d = c2322d.mo3680d();
                                                        if (strMo3680d != null) {
                                                            c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!c2322d.f7476d) {
                                                            str = null;
                                                            r12 = c10516c5;
                                                            if (!c2322d.f7476d) {
                                                            }
                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                            if (str == null) {
                                                                C2322d.m3658O(c2322d, arrayList);
                                                                if (c2322d.m3673T()) {
                                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r12 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r12, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str113 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference14 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference14.set(cVar);
                                                                    }
                                                                    Unit unit13 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r13 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r13, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str114 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference15 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference15.set(cVar);
                                                                    }
                                                                    Unit unit14 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7515a = c10516c5;
                                                            this.f7517c = 5;
                                                            obj = C2322d.m3657N(c2322d, this);
                                                            c10516c6 = c10516c5;
                                                            if (obj != enumC18475a) {
                                                                str = (String) obj;
                                                                r12 = c10516c6;
                                                                if (!c2322d.f7476d) {
                                                                }
                                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                if (str == null) {
                                                                    C2322d.m3658O(c2322d, arrayList);
                                                                    if (c2322d.m3673T()) {
                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r14 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r14, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str115 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference16 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference16.set(cVar);
                                                                        }
                                                                        Unit unit15 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r15 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r15, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str116 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference17 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference17.set(cVar);
                                                                        }
                                                                        Unit unit16 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        this.f7515a = c10516c2;
                                        this.f7517c = 2;
                                        c10516c3 = c10516c2;
                                        if (abstractC4089a.mo6130L(this) != enumC18475a) {
                                            String str20 = c2322d.f7479g;
                                            interfaceC4124r0 = c2322d.f7493u;
                                            c10516c4 = c10516c3;
                                            if (interfaceC4124r0 != null) {
                                                String str117 = c2322d.f7479g;
                                                c4059j0 = c2322d.f7491s;
                                                c10516c5 = c10516c4;
                                                if (c4059j0 != null) {
                                                    String str118 = c2322d.f7479g;
                                                    C4054H.m6148g(c2322d.f7473a);
                                                    C4130u0.m6269m(c2322d.f7483k);
                                                    C4130u0.m6269m(c2322d.f7484l);
                                                    C4130u0.m6269m(c2322d.f7482j);
                                                    strMo3680d = c2322d.mo3680d();
                                                    if (strMo3680d != null) {
                                                        c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                    }
                                                    Thread.currentThread().getName();
                                                    if (!c2322d.f7476d) {
                                                        str = null;
                                                        r12 = c10516c5;
                                                        if (!c2322d.f7476d) {
                                                        }
                                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                        if (str == null) {
                                                            C2322d.m3658O(c2322d, arrayList);
                                                            if (c2322d.m3673T()) {
                                                                c2322d.f7485m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r16 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r16, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str119 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference18 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference18.set(cVar);
                                                                }
                                                                Unit unit17 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                        } else {
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r17 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r17, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str1110 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference19 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference19.set(cVar);
                                                                }
                                                                Unit unit18 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                        }
                                                        break;
                                                    } else {
                                                        this.f7515a = c10516c5;
                                                        this.f7517c = 5;
                                                        obj = C2322d.m3657N(c2322d, this);
                                                        c10516c6 = c10516c5;
                                                        if (obj != enumC18475a) {
                                                            str = (String) obj;
                                                            r12 = c10516c6;
                                                            if (!c2322d.f7476d) {
                                                            }
                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                            if (str == null) {
                                                                C2322d.m3658O(c2322d, arrayList);
                                                                if (c2322d.m3673T()) {
                                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r18 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r18, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str1111 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference110 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference110.set(cVar);
                                                                    }
                                                                    Unit unit19 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r19 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r19, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str1112 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference111 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference111.set(cVar);
                                                                    }
                                                                    Unit unit110 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    this.f7515a = c10516c4;
                                                    this.f7517c = 4;
                                                    c10516c5 = c10516c4;
                                                    if (c4059j0.mo6130L(this) != enumC18475a) {
                                                        String str1113 = c2322d.f7479g;
                                                        C4054H.m6148g(c2322d.f7473a);
                                                        C4130u0.m6269m(c2322d.f7483k);
                                                        C4130u0.m6269m(c2322d.f7484l);
                                                        C4130u0.m6269m(c2322d.f7482j);
                                                        strMo3680d = c2322d.mo3680d();
                                                        if (strMo3680d != null) {
                                                            c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!c2322d.f7476d) {
                                                            str = null;
                                                            r12 = c10516c5;
                                                            if (!c2322d.f7476d) {
                                                            }
                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                            if (str == null) {
                                                                C2322d.m3658O(c2322d, arrayList);
                                                                if (c2322d.m3673T()) {
                                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r110, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str1114 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference112 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference112.set(cVar);
                                                                    }
                                                                    Unit unit111 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r111, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str1115 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference113 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference113.set(cVar);
                                                                    }
                                                                    Unit unit112 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7515a = c10516c5;
                                                            this.f7517c = 5;
                                                            obj = C2322d.m3657N(c2322d, this);
                                                            c10516c6 = c10516c5;
                                                            if (obj != enumC18475a) {
                                                                str = (String) obj;
                                                                r12 = c10516c6;
                                                                if (!c2322d.f7476d) {
                                                                }
                                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                if (str == null) {
                                                                    C2322d.m3658O(c2322d, arrayList);
                                                                    if (c2322d.m3673T()) {
                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r112, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str1116 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference114 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference114.set(cVar);
                                                                        }
                                                                        Unit unit113 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r113, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str1117 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference115 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference115.set(cVar);
                                                                        }
                                                                        Unit unit114 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.f7515a = c10516c3;
                                                this.f7517c = 3;
                                                c10516c4 = c10516c3;
                                                if (interfaceC4124r0.mo6130L(this) != enumC18475a) {
                                                    String str1118 = c2322d.f7479g;
                                                    c4059j0 = c2322d.f7491s;
                                                    c10516c5 = c10516c4;
                                                    if (c4059j0 != null) {
                                                        String str1119 = c2322d.f7479g;
                                                        C4054H.m6148g(c2322d.f7473a);
                                                        C4130u0.m6269m(c2322d.f7483k);
                                                        C4130u0.m6269m(c2322d.f7484l);
                                                        C4130u0.m6269m(c2322d.f7482j);
                                                        strMo3680d = c2322d.mo3680d();
                                                        if (strMo3680d != null) {
                                                            c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!c2322d.f7476d) {
                                                            str = null;
                                                            r12 = c10516c5;
                                                            if (!c2322d.f7476d) {
                                                            }
                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                            if (str == null) {
                                                                C2322d.m3658O(c2322d, arrayList);
                                                                if (c2322d.m3673T()) {
                                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r114, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str11110 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference116 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference116.set(cVar);
                                                                    }
                                                                    Unit unit115 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r115, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str11111 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference117 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference117.set(cVar);
                                                                    }
                                                                    Unit unit116 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7515a = c10516c5;
                                                            this.f7517c = 5;
                                                            obj = C2322d.m3657N(c2322d, this);
                                                            c10516c6 = c10516c5;
                                                            if (obj != enumC18475a) {
                                                                str = (String) obj;
                                                                r12 = c10516c6;
                                                                if (!c2322d.f7476d) {
                                                                }
                                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                if (str == null) {
                                                                    C2322d.m3658O(c2322d, arrayList);
                                                                    if (c2322d.m3673T()) {
                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r116 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r116, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str11112 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference118 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference118.set(cVar);
                                                                        }
                                                                        Unit unit117 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r117 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r117, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str11113 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference119 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference119.set(cVar);
                                                                        }
                                                                        Unit unit118 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        this.f7515a = c10516c4;
                                                        this.f7517c = 4;
                                                        c10516c5 = c10516c4;
                                                        if (c4059j0.mo6130L(this) != enumC18475a) {
                                                            String str11114 = c2322d.f7479g;
                                                            C4054H.m6148g(c2322d.f7473a);
                                                            C4130u0.m6269m(c2322d.f7483k);
                                                            C4130u0.m6269m(c2322d.f7484l);
                                                            C4130u0.m6269m(c2322d.f7482j);
                                                            strMo3680d = c2322d.mo3680d();
                                                            if (strMo3680d != null) {
                                                                c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                            }
                                                            Thread.currentThread().getName();
                                                            if (!c2322d.f7476d) {
                                                                str = null;
                                                                r12 = c10516c5;
                                                                if (!c2322d.f7476d) {
                                                                }
                                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                if (str == null) {
                                                                    C2322d.m3658O(c2322d, arrayList);
                                                                    if (c2322d.m3673T()) {
                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r118 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r118, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str11115 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference1110 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference1110.set(cVar);
                                                                        }
                                                                        Unit unit119 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r119 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r119, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str11116 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference1111 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference1111.set(cVar);
                                                                        }
                                                                        Unit unit1110 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            } else {
                                                                this.f7515a = c10516c5;
                                                                this.f7517c = 5;
                                                                obj = C2322d.m3657N(c2322d, this);
                                                                c10516c6 = c10516c5;
                                                                if (obj != enumC18475a) {
                                                                    str = (String) obj;
                                                                    r12 = c10516c6;
                                                                    if (!c2322d.f7476d) {
                                                                    }
                                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                    if (str == null) {
                                                                        C2322d.m3658O(c2322d, arrayList);
                                                                        if (c2322d.m3673T()) {
                                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                                        }
                                                                        arrayList.size();
                                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                        if (mediaLibraryM15114d0 != null) {
                                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        C3753g c3753gM15136r1110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                        this.f7515a = r12;
                                                                        this.f7516b = arrayList;
                                                                        this.f7517c = 6;
                                                                        obj = C15515P0.m19376a(c3753gM15136r1110, this);
                                                                        if (obj != enumC18475a) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            c10516c7 = (C10516c) obj;
                                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = c10516c7;
                                                                            String str11117 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference1112 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference1112.set(cVar);
                                                                            }
                                                                            Unit unit1111 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        }
                                                                    } else {
                                                                        arrayList.size();
                                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                        if (mediaLibraryM15114d0 != null) {
                                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        C3753g c3753gM15136r1111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                        this.f7515a = r12;
                                                                        this.f7516b = arrayList;
                                                                        this.f7517c = 6;
                                                                        obj = C15515P0.m19376a(c3753gM15136r1111, this);
                                                                        if (obj != enumC18475a) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            c10516c7 = (C10516c) obj;
                                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = c10516c7;
                                                                            String str11118 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference1113 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference1113.set(cVar);
                                                                            }
                                                                            Unit unit1112 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    this.f7515a = c10516c8;
                                    this.f7517c = 1;
                                    c10516c2 = c10516c8;
                                    if (c4059j1.mo6130L(this) != enumC18475a) {
                                        String str21 = c2322d.f7479g;
                                        abstractC4089a = c2322d.f7492t;
                                        c10516c3 = c10516c2;
                                        if (abstractC4089a != null) {
                                            String str22 = c2322d.f7479g;
                                            interfaceC4124r0 = c2322d.f7493u;
                                            c10516c4 = c10516c3;
                                            if (interfaceC4124r0 != null) {
                                                String str11119 = c2322d.f7479g;
                                                c4059j0 = c2322d.f7491s;
                                                c10516c5 = c10516c4;
                                                if (c4059j0 != null) {
                                                    String str111110 = c2322d.f7479g;
                                                    C4054H.m6148g(c2322d.f7473a);
                                                    C4130u0.m6269m(c2322d.f7483k);
                                                    C4130u0.m6269m(c2322d.f7484l);
                                                    C4130u0.m6269m(c2322d.f7482j);
                                                    strMo3680d = c2322d.mo3680d();
                                                    if (strMo3680d != null) {
                                                        c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                    }
                                                    Thread.currentThread().getName();
                                                    if (!c2322d.f7476d) {
                                                        str = null;
                                                        r12 = c10516c5;
                                                        if (!c2322d.f7476d) {
                                                        }
                                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                        if (str == null) {
                                                            C2322d.m3658O(c2322d, arrayList);
                                                            if (c2322d.m3673T()) {
                                                                c2322d.f7485m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r1112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r1112, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str111111 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference1114 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference1114.set(cVar);
                                                                }
                                                                Unit unit1113 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                        } else {
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r1113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r1113, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str111112 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference1115 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference1115.set(cVar);
                                                                }
                                                                Unit unit1114 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                        }
                                                        break;
                                                    } else {
                                                        this.f7515a = c10516c5;
                                                        this.f7517c = 5;
                                                        obj = C2322d.m3657N(c2322d, this);
                                                        c10516c6 = c10516c5;
                                                        if (obj != enumC18475a) {
                                                            str = (String) obj;
                                                            r12 = c10516c6;
                                                            if (!c2322d.f7476d) {
                                                            }
                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                            if (str == null) {
                                                                C2322d.m3658O(c2322d, arrayList);
                                                                if (c2322d.m3673T()) {
                                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r1114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r1114, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str111113 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference1116 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference1116.set(cVar);
                                                                    }
                                                                    Unit unit1115 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r1115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r1115, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str111114 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference1117 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference1117.set(cVar);
                                                                    }
                                                                    Unit unit1116 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    this.f7515a = c10516c4;
                                                    this.f7517c = 4;
                                                    c10516c5 = c10516c4;
                                                    if (c4059j0.mo6130L(this) != enumC18475a) {
                                                        String str111115 = c2322d.f7479g;
                                                        C4054H.m6148g(c2322d.f7473a);
                                                        C4130u0.m6269m(c2322d.f7483k);
                                                        C4130u0.m6269m(c2322d.f7484l);
                                                        C4130u0.m6269m(c2322d.f7482j);
                                                        strMo3680d = c2322d.mo3680d();
                                                        if (strMo3680d != null) {
                                                            c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!c2322d.f7476d) {
                                                            str = null;
                                                            r12 = c10516c5;
                                                            if (!c2322d.f7476d) {
                                                            }
                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                            if (str == null) {
                                                                C2322d.m3658O(c2322d, arrayList);
                                                                if (c2322d.m3673T()) {
                                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r1116 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r1116, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str111116 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference1118 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference1118.set(cVar);
                                                                    }
                                                                    Unit unit1117 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r1117 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r1117, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str111117 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference1119 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference1119.set(cVar);
                                                                    }
                                                                    Unit unit1118 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7515a = c10516c5;
                                                            this.f7517c = 5;
                                                            obj = C2322d.m3657N(c2322d, this);
                                                            c10516c6 = c10516c5;
                                                            if (obj != enumC18475a) {
                                                                str = (String) obj;
                                                                r12 = c10516c6;
                                                                if (!c2322d.f7476d) {
                                                                }
                                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                if (str == null) {
                                                                    C2322d.m3658O(c2322d, arrayList);
                                                                    if (c2322d.m3673T()) {
                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r1118 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r1118, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str111118 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference11110 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference11110.set(cVar);
                                                                        }
                                                                        Unit unit1119 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r1119 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r1119, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str111119 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference11111 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference11111.set(cVar);
                                                                        }
                                                                        Unit unit11110 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.f7515a = c10516c3;
                                                this.f7517c = 3;
                                                c10516c4 = c10516c3;
                                                if (interfaceC4124r0.mo6130L(this) != enumC18475a) {
                                                    String str111120 = c2322d.f7479g;
                                                    c4059j0 = c2322d.f7491s;
                                                    c10516c5 = c10516c4;
                                                    if (c4059j0 != null) {
                                                        String str1111110 = c2322d.f7479g;
                                                        C4054H.m6148g(c2322d.f7473a);
                                                        C4130u0.m6269m(c2322d.f7483k);
                                                        C4130u0.m6269m(c2322d.f7484l);
                                                        C4130u0.m6269m(c2322d.f7482j);
                                                        strMo3680d = c2322d.mo3680d();
                                                        if (strMo3680d != null) {
                                                            c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!c2322d.f7476d) {
                                                            str = null;
                                                            r12 = c10516c5;
                                                            if (!c2322d.f7476d) {
                                                            }
                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                            if (str == null) {
                                                                C2322d.m3658O(c2322d, arrayList);
                                                                if (c2322d.m3673T()) {
                                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r11110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r11110, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str1111111 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference11112 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference11112.set(cVar);
                                                                    }
                                                                    Unit unit11111 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r11111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r11111, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str1111112 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference11113 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference11113.set(cVar);
                                                                    }
                                                                    Unit unit11112 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7515a = c10516c5;
                                                            this.f7517c = 5;
                                                            obj = C2322d.m3657N(c2322d, this);
                                                            c10516c6 = c10516c5;
                                                            if (obj != enumC18475a) {
                                                                str = (String) obj;
                                                                r12 = c10516c6;
                                                                if (!c2322d.f7476d) {
                                                                }
                                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                if (str == null) {
                                                                    C2322d.m3658O(c2322d, arrayList);
                                                                    if (c2322d.m3673T()) {
                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r11112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r11112, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str1111113 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference11114 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference11114.set(cVar);
                                                                        }
                                                                        Unit unit11113 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r11113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r11113, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str1111114 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference11115 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference11115.set(cVar);
                                                                        }
                                                                        Unit unit11114 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        this.f7515a = c10516c4;
                                                        this.f7517c = 4;
                                                        c10516c5 = c10516c4;
                                                        if (c4059j0.mo6130L(this) != enumC18475a) {
                                                            String str1111115 = c2322d.f7479g;
                                                            C4054H.m6148g(c2322d.f7473a);
                                                            C4130u0.m6269m(c2322d.f7483k);
                                                            C4130u0.m6269m(c2322d.f7484l);
                                                            C4130u0.m6269m(c2322d.f7482j);
                                                            strMo3680d = c2322d.mo3680d();
                                                            if (strMo3680d != null) {
                                                                c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                            }
                                                            Thread.currentThread().getName();
                                                            if (!c2322d.f7476d) {
                                                                str = null;
                                                                r12 = c10516c5;
                                                                if (!c2322d.f7476d) {
                                                                }
                                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                if (str == null) {
                                                                    C2322d.m3658O(c2322d, arrayList);
                                                                    if (c2322d.m3673T()) {
                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r11114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r11114, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str1111116 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference11116 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference11116.set(cVar);
                                                                        }
                                                                        Unit unit11115 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r11115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r11115, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str1111117 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference11117 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference11117.set(cVar);
                                                                        }
                                                                        Unit unit11116 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            } else {
                                                                this.f7515a = c10516c5;
                                                                this.f7517c = 5;
                                                                obj = C2322d.m3657N(c2322d, this);
                                                                c10516c6 = c10516c5;
                                                                if (obj != enumC18475a) {
                                                                    str = (String) obj;
                                                                    r12 = c10516c6;
                                                                    if (!c2322d.f7476d) {
                                                                    }
                                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                    if (str == null) {
                                                                        C2322d.m3658O(c2322d, arrayList);
                                                                        if (c2322d.m3673T()) {
                                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                                        }
                                                                        arrayList.size();
                                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                        if (mediaLibraryM15114d0 != null) {
                                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        C3753g c3753gM15136r11116 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                        this.f7515a = r12;
                                                                        this.f7516b = arrayList;
                                                                        this.f7517c = 6;
                                                                        obj = C15515P0.m19376a(c3753gM15136r11116, this);
                                                                        if (obj != enumC18475a) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            c10516c7 = (C10516c) obj;
                                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = c10516c7;
                                                                            String str1111118 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference11118 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference11118.set(cVar);
                                                                            }
                                                                            Unit unit11117 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        }
                                                                    } else {
                                                                        arrayList.size();
                                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                        if (mediaLibraryM15114d0 != null) {
                                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        C3753g c3753gM15136r11117 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                        this.f7515a = r12;
                                                                        this.f7516b = arrayList;
                                                                        this.f7517c = 6;
                                                                        obj = C15515P0.m19376a(c3753gM15136r11117, this);
                                                                        if (obj != enumC18475a) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            c10516c7 = (C10516c) obj;
                                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = c10516c7;
                                                                            String str1111119 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference11119 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference11119.set(cVar);
                                                                            }
                                                                            Unit unit11118 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            this.f7515a = c10516c2;
                                            this.f7517c = 2;
                                            c10516c3 = c10516c2;
                                            if (abstractC4089a.mo6130L(this) != enumC18475a) {
                                                String str23 = c2322d.f7479g;
                                                interfaceC4124r0 = c2322d.f7493u;
                                                c10516c4 = c10516c3;
                                                if (interfaceC4124r0 != null) {
                                                    String str111121 = c2322d.f7479g;
                                                    c4059j0 = c2322d.f7491s;
                                                    c10516c5 = c10516c4;
                                                    if (c4059j0 != null) {
                                                        String str11111110 = c2322d.f7479g;
                                                        C4054H.m6148g(c2322d.f7473a);
                                                        C4130u0.m6269m(c2322d.f7483k);
                                                        C4130u0.m6269m(c2322d.f7484l);
                                                        C4130u0.m6269m(c2322d.f7482j);
                                                        strMo3680d = c2322d.mo3680d();
                                                        if (strMo3680d != null) {
                                                            c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!c2322d.f7476d) {
                                                            str = null;
                                                            r12 = c10516c5;
                                                            if (!c2322d.f7476d) {
                                                            }
                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                            if (str == null) {
                                                                C2322d.m3658O(c2322d, arrayList);
                                                                if (c2322d.m3673T()) {
                                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r11118 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r11118, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str11111111 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference111110 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference111110.set(cVar);
                                                                    }
                                                                    Unit unit11119 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                if (mediaLibraryM15114d0 != null) {
                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                C3753g c3753gM15136r11119 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                this.f7515a = r12;
                                                                this.f7516b = arrayList;
                                                                this.f7517c = 6;
                                                                obj = C15515P0.m19376a(c3753gM15136r11119, this);
                                                                if (obj != enumC18475a) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    c10516c7 = (C10516c) obj;
                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = c10516c7;
                                                                    String str11111112 = c2322d.f7479g;
                                                                    Thread.currentThread().getName();
                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                        sVMediaError = r12.f38411a;
                                                                        if (sVMediaError != null) {
                                                                            enumC10513aCode = sVMediaError.code();
                                                                        } else {
                                                                            enumC10513aCode = null;
                                                                        }
                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<InterfaceC2854a.c> atomicReference111111 = c2322d.f7495w;
                                                                        if (z10) {
                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                        } else {
                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                        }
                                                                        atomicReference111111.set(cVar);
                                                                    }
                                                                    Unit unit111110 = Unit.f64582a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7515a = c10516c5;
                                                            this.f7517c = 5;
                                                            obj = C2322d.m3657N(c2322d, this);
                                                            c10516c6 = c10516c5;
                                                            if (obj != enumC18475a) {
                                                                str = (String) obj;
                                                                r12 = c10516c6;
                                                                if (!c2322d.f7476d) {
                                                                }
                                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                if (str == null) {
                                                                    C2322d.m3658O(c2322d, arrayList);
                                                                    if (c2322d.m3673T()) {
                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r111110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r111110, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str11111113 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference111112 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference111112.set(cVar);
                                                                        }
                                                                        Unit unit111111 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r111111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r111111, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str11111114 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference111113 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference111113.set(cVar);
                                                                        }
                                                                        Unit unit111112 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        this.f7515a = c10516c4;
                                                        this.f7517c = 4;
                                                        c10516c5 = c10516c4;
                                                        if (c4059j0.mo6130L(this) != enumC18475a) {
                                                            String str11111115 = c2322d.f7479g;
                                                            C4054H.m6148g(c2322d.f7473a);
                                                            C4130u0.m6269m(c2322d.f7483k);
                                                            C4130u0.m6269m(c2322d.f7484l);
                                                            C4130u0.m6269m(c2322d.f7482j);
                                                            strMo3680d = c2322d.mo3680d();
                                                            if (strMo3680d != null) {
                                                                c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                            }
                                                            Thread.currentThread().getName();
                                                            if (!c2322d.f7476d) {
                                                                str = null;
                                                                r12 = c10516c5;
                                                                if (!c2322d.f7476d) {
                                                                }
                                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                if (str == null) {
                                                                    C2322d.m3658O(c2322d, arrayList);
                                                                    if (c2322d.m3673T()) {
                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r111112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r111112, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str11111116 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference111114 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference111114.set(cVar);
                                                                        }
                                                                        Unit unit111113 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r111113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r111113, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str11111117 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference111115 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference111115.set(cVar);
                                                                        }
                                                                        Unit unit111114 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            } else {
                                                                this.f7515a = c10516c5;
                                                                this.f7517c = 5;
                                                                obj = C2322d.m3657N(c2322d, this);
                                                                c10516c6 = c10516c5;
                                                                if (obj != enumC18475a) {
                                                                    str = (String) obj;
                                                                    r12 = c10516c6;
                                                                    if (!c2322d.f7476d) {
                                                                    }
                                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                    if (str == null) {
                                                                        C2322d.m3658O(c2322d, arrayList);
                                                                        if (c2322d.m3673T()) {
                                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                                        }
                                                                        arrayList.size();
                                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                        if (mediaLibraryM15114d0 != null) {
                                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        C3753g c3753gM15136r111114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                        this.f7515a = r12;
                                                                        this.f7516b = arrayList;
                                                                        this.f7517c = 6;
                                                                        obj = C15515P0.m19376a(c3753gM15136r111114, this);
                                                                        if (obj != enumC18475a) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            c10516c7 = (C10516c) obj;
                                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = c10516c7;
                                                                            String str11111118 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference111116 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference111116.set(cVar);
                                                                            }
                                                                            Unit unit111115 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        }
                                                                    } else {
                                                                        arrayList.size();
                                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                        if (mediaLibraryM15114d0 != null) {
                                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        C3753g c3753gM15136r111115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                        this.f7515a = r12;
                                                                        this.f7516b = arrayList;
                                                                        this.f7517c = 6;
                                                                        obj = C15515P0.m19376a(c3753gM15136r111115, this);
                                                                        if (obj != enumC18475a) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            c10516c7 = (C10516c) obj;
                                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = c10516c7;
                                                                            String str11111119 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference111117 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference111117.set(cVar);
                                                                            }
                                                                            Unit unit111116 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    this.f7515a = c10516c3;
                                                    this.f7517c = 3;
                                                    c10516c4 = c10516c3;
                                                    if (interfaceC4124r0.mo6130L(this) != enumC18475a) {
                                                        String str111122 = c2322d.f7479g;
                                                        c4059j0 = c2322d.f7491s;
                                                        c10516c5 = c10516c4;
                                                        if (c4059j0 != null) {
                                                            String str111111110 = c2322d.f7479g;
                                                            C4054H.m6148g(c2322d.f7473a);
                                                            C4130u0.m6269m(c2322d.f7483k);
                                                            C4130u0.m6269m(c2322d.f7484l);
                                                            C4130u0.m6269m(c2322d.f7482j);
                                                            strMo3680d = c2322d.mo3680d();
                                                            if (strMo3680d != null) {
                                                                c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                            }
                                                            Thread.currentThread().getName();
                                                            if (!c2322d.f7476d) {
                                                                str = null;
                                                                r12 = c10516c5;
                                                                if (!c2322d.f7476d) {
                                                                }
                                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                if (str == null) {
                                                                    C2322d.m3658O(c2322d, arrayList);
                                                                    if (c2322d.m3673T()) {
                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r111116 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r111116, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str111111111 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference111118 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference111118.set(cVar);
                                                                        }
                                                                        Unit unit111117 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                    if (mediaLibraryM15114d0 != null) {
                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    C3753g c3753gM15136r111117 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                    this.f7515a = r12;
                                                                    this.f7516b = arrayList;
                                                                    this.f7517c = 6;
                                                                    obj = C15515P0.m19376a(c3753gM15136r111117, this);
                                                                    if (obj != enumC18475a) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        c10516c7 = (C10516c) obj;
                                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = c10516c7;
                                                                        String str111111112 = c2322d.f7479g;
                                                                        Thread.currentThread().getName();
                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                            sVMediaError = r12.f38411a;
                                                                            if (sVMediaError != null) {
                                                                                enumC10513aCode = sVMediaError.code();
                                                                            } else {
                                                                                enumC10513aCode = null;
                                                                            }
                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<InterfaceC2854a.c> atomicReference111119 = c2322d.f7495w;
                                                                            if (z10) {
                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                            } else {
                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                            }
                                                                            atomicReference111119.set(cVar);
                                                                        }
                                                                        Unit unit111118 = Unit.f64582a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            } else {
                                                                this.f7515a = c10516c5;
                                                                this.f7517c = 5;
                                                                obj = C2322d.m3657N(c2322d, this);
                                                                c10516c6 = c10516c5;
                                                                if (obj != enumC18475a) {
                                                                    str = (String) obj;
                                                                    r12 = c10516c6;
                                                                    if (!c2322d.f7476d) {
                                                                    }
                                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                    if (str == null) {
                                                                        C2322d.m3658O(c2322d, arrayList);
                                                                        if (c2322d.m3673T()) {
                                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                                        }
                                                                        arrayList.size();
                                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                        if (mediaLibraryM15114d0 != null) {
                                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        C3753g c3753gM15136r111118 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                        this.f7515a = r12;
                                                                        this.f7516b = arrayList;
                                                                        this.f7517c = 6;
                                                                        obj = C15515P0.m19376a(c3753gM15136r111118, this);
                                                                        if (obj != enumC18475a) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            c10516c7 = (C10516c) obj;
                                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = c10516c7;
                                                                            String str111111113 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference1111110 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference1111110.set(cVar);
                                                                            }
                                                                            Unit unit111119 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        }
                                                                    } else {
                                                                        arrayList.size();
                                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                        if (mediaLibraryM15114d0 != null) {
                                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        C3753g c3753gM15136r111119 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                        this.f7515a = r12;
                                                                        this.f7516b = arrayList;
                                                                        this.f7517c = 6;
                                                                        obj = C15515P0.m19376a(c3753gM15136r111119, this);
                                                                        if (obj != enumC18475a) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            c10516c7 = (C10516c) obj;
                                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = c10516c7;
                                                                            String str111111114 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference1111111 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference1111111.set(cVar);
                                                                            }
                                                                            Unit unit1111110 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            this.f7515a = c10516c4;
                                                            this.f7517c = 4;
                                                            c10516c5 = c10516c4;
                                                            if (c4059j0.mo6130L(this) != enumC18475a) {
                                                                String str111111115 = c2322d.f7479g;
                                                                C4054H.m6148g(c2322d.f7473a);
                                                                C4130u0.m6269m(c2322d.f7483k);
                                                                C4130u0.m6269m(c2322d.f7484l);
                                                                C4130u0.m6269m(c2322d.f7482j);
                                                                strMo3680d = c2322d.mo3680d();
                                                                if (strMo3680d != null && strMo3680d.length() > 0) {
                                                                    c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                                }
                                                                Thread.currentThread().getName();
                                                                if (!c2322d.f7476d) {
                                                                    str = null;
                                                                    r12 = c10516c5;
                                                                    if (!c2322d.f7476d) {
                                                                    }
                                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                    if (str == null) {
                                                                        C2322d.m3658O(c2322d, arrayList);
                                                                        if (c2322d.m3673T()) {
                                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                                        }
                                                                        arrayList.size();
                                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                        if (mediaLibraryM15114d0 != null) {
                                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        C3753g c3753gM15136r1111110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                        this.f7515a = r12;
                                                                        this.f7516b = arrayList;
                                                                        this.f7517c = 6;
                                                                        obj = C15515P0.m19376a(c3753gM15136r1111110, this);
                                                                        if (obj != enumC18475a) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            c10516c7 = (C10516c) obj;
                                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = c10516c7;
                                                                            String str111111116 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference1111112 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference1111112.set(cVar);
                                                                            }
                                                                            Unit unit1111111 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        }
                                                                    } else {
                                                                        arrayList.size();
                                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                        if (mediaLibraryM15114d0 != null) {
                                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        C3753g c3753gM15136r1111111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                        this.f7515a = r12;
                                                                        this.f7516b = arrayList;
                                                                        this.f7517c = 6;
                                                                        obj = C15515P0.m19376a(c3753gM15136r1111111, this);
                                                                        if (obj != enumC18475a) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            c10516c7 = (C10516c) obj;
                                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = c10516c7;
                                                                            String str111111117 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference1111113 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference1111113.set(cVar);
                                                                            }
                                                                            Unit unit1111112 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        }
                                                                    }
                                                                    break;
                                                                } else {
                                                                    this.f7515a = c10516c5;
                                                                    this.f7517c = 5;
                                                                    obj = C2322d.m3657N(c2322d, this);
                                                                    c10516c6 = c10516c5;
                                                                    if (obj != enumC18475a) {
                                                                        str = (String) obj;
                                                                        r12 = c10516c6;
                                                                        if (!c2322d.f7476d && str == null) {
                                                                            C2322d.m3660U("save() collaborative playlist NOT saved: the signed-in user has no social profile id");
                                                                            C1074f.m1792b(c2322d.f7478f, "save() collaborative playlist NOT saved: the signed-in user has no social profile id", EnumC3240a.SESSION, 12);
                                                                            c10516c = new C10516c(new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
                                                                            r12 = c10516c;
                                                                            String str111111118 = c2322d.f7479g;
                                                                            Thread.currentThread().getName();
                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                sVMediaError = r12.f38411a;
                                                                                if (sVMediaError != null) {
                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                } else {
                                                                                    enumC10513aCode = null;
                                                                                }
                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<InterfaceC2854a.c> atomicReference1111114 = c2322d.f7495w;
                                                                                if (z10) {
                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                } else {
                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                }
                                                                                atomicReference1111114.set(cVar);
                                                                            }
                                                                            Unit unit1111113 = Unit.f64582a;
                                                                            r11 = r12;
                                                                        } else {
                                                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                                            if (str == null) {
                                                                                C2322d.m3658O(c2322d, arrayList);
                                                                                try {
                                                                                    if (c2322d.m3673T()) {
                                                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                                                    }
                                                                                    arrayList.size();
                                                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                                    if (mediaLibraryM15114d0 != null) {
                                                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                                    }
                                                                                    try {
                                                                                        C3753g c3753gM15136r1111112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                                        this.f7515a = r12;
                                                                                        this.f7516b = arrayList;
                                                                                        this.f7517c = 6;
                                                                                        obj = C15515P0.m19376a(c3753gM15136r1111112, this);
                                                                                        if (obj != enumC18475a) {
                                                                                            r10 = r12;
                                                                                            arrayList2 = arrayList;
                                                                                            c10516c7 = (C10516c) obj;
                                                                                            try {
                                                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                                                r12 = c10516c7;
                                                                                            } catch (Exception e10) {
                                                                                                e = e10;
                                                                                                r10 = c10516c7;
                                                                                                try {
                                                                                                    c2322d.f7495w.set(InterfaceC2854a.c.IDLE);
                                                                                                    e.toString();
                                                                                                    C2322d.m3660U("exception while saving playlist " + e);
                                                                                                    c10516c = r10;
                                                                                                    r12 = c10516c;
                                                                                                } catch (Exception e11) {
                                                                                                    r12 = r10;
                                                                                                    e = e11;
                                                                                                    C4060K.m6151c(Log.e(c2322d.f7479g, "exception in with context while saving playlist " + e));
                                                                                                    r11 = r12;
                                                                                                }
                                                                                            }
                                                                                            String str111111119 = c2322d.f7479g;
                                                                                            Thread.currentThread().getName();
                                                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                                sVMediaError = r12.f38411a;
                                                                                                if (sVMediaError != null) {
                                                                                                    enumC10513aCode = sVMediaError.code();
                                                                                                } else {
                                                                                                    enumC10513aCode = null;
                                                                                                }
                                                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                                    z10 = false;
                                                                                                }
                                                                                                AtomicReference<InterfaceC2854a.c> atomicReference1111115 = c2322d.f7495w;
                                                                                                if (z10) {
                                                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                                                } else {
                                                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                                                }
                                                                                                atomicReference1111115.set(cVar);
                                                                                            }
                                                                                            Unit unit1111114 = Unit.f64582a;
                                                                                            r11 = r12;
                                                                                        }
                                                                                    } catch (Exception e12) {
                                                                                        e = e12;
                                                                                        e = e;
                                                                                        r10 = r12;
                                                                                        c2322d.f7495w.set(InterfaceC2854a.c.IDLE);
                                                                                        e.toString();
                                                                                        C2322d.m3660U("exception while saving playlist " + e);
                                                                                        c10516c = r10;
                                                                                        r12 = c10516c;
                                                                                        String str1111111110 = c2322d.f7479g;
                                                                                        Thread.currentThread().getName();
                                                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                            sVMediaError = r12.f38411a;
                                                                                            if (sVMediaError != null) {
                                                                                                enumC10513aCode = sVMediaError.code();
                                                                                            } else {
                                                                                                enumC10513aCode = null;
                                                                                            }
                                                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                                z10 = false;
                                                                                            }
                                                                                            AtomicReference<InterfaceC2854a.c> atomicReference1111116 = c2322d.f7495w;
                                                                                            if (z10) {
                                                                                                cVar = InterfaceC2854a.c.SAVED;
                                                                                            } else {
                                                                                                cVar = InterfaceC2854a.c.IDLE;
                                                                                            }
                                                                                            atomicReference1111116.set(cVar);
                                                                                        }
                                                                                        Unit unit1111115 = Unit.f64582a;
                                                                                        r11 = r12;
                                                                                        String str24 = c2322d.f7479g;
                                                                                        SVMediaError sVMediaError2 = r11.f38411a;
                                                                                        Objects.toString(sVMediaError2 != null ? sVMediaError2.code() : null);
                                                                                        return r11;
                                                                                    }
                                                                                } catch (Exception e13) {
                                                                                    e = e13;
                                                                                    e = e;
                                                                                    r10 = r12;
                                                                                    c2322d.f7495w.set(InterfaceC2854a.c.IDLE);
                                                                                    e.toString();
                                                                                    C2322d.m3660U("exception while saving playlist " + e);
                                                                                    c10516c = r10;
                                                                                    r12 = c10516c;
                                                                                    String str1111111111 = c2322d.f7479g;
                                                                                    Thread.currentThread().getName();
                                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                        sVMediaError = r12.f38411a;
                                                                                        if (sVMediaError != null) {
                                                                                            enumC10513aCode = sVMediaError.code();
                                                                                        } else {
                                                                                            enumC10513aCode = null;
                                                                                        }
                                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                            z10 = false;
                                                                                        }
                                                                                        AtomicReference<InterfaceC2854a.c> atomicReference1111117 = c2322d.f7495w;
                                                                                        if (z10) {
                                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                                        } else {
                                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                                        }
                                                                                        atomicReference1111117.set(cVar);
                                                                                    }
                                                                                    Unit unit1111116 = Unit.f64582a;
                                                                                    r11 = r12;
                                                                                    String str25 = c2322d.f7479g;
                                                                                    SVMediaError sVMediaError3 = r11.f38411a;
                                                                                    Objects.toString(sVMediaError3 != null ? sVMediaError3.code() : null);
                                                                                    return r11;
                                                                                }
                                                                            } else {
                                                                                arrayList.size();
                                                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                                                if (mediaLibraryM15114d0 != null) {
                                                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                                                }
                                                                                C3753g c3753gM15136r1111113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                                                this.f7515a = r12;
                                                                                this.f7516b = arrayList;
                                                                                this.f7517c = 6;
                                                                                obj = C15515P0.m19376a(c3753gM15136r1111113, this);
                                                                                if (obj != enumC18475a) {
                                                                                    r10 = r12;
                                                                                    arrayList2 = arrayList;
                                                                                    c10516c7 = (C10516c) obj;
                                                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                                    r12 = c10516c7;
                                                                                    String str1111111112 = c2322d.f7479g;
                                                                                    Thread.currentThread().getName();
                                                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                                        sVMediaError = r12.f38411a;
                                                                                        if (sVMediaError != null) {
                                                                                            enumC10513aCode = sVMediaError.code();
                                                                                        } else {
                                                                                            enumC10513aCode = null;
                                                                                        }
                                                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                                            z10 = false;
                                                                                        }
                                                                                        AtomicReference<InterfaceC2854a.c> atomicReference1111118 = c2322d.f7495w;
                                                                                        if (z10) {
                                                                                            cVar = InterfaceC2854a.c.SAVED;
                                                                                        } else {
                                                                                            cVar = InterfaceC2854a.c.IDLE;
                                                                                        }
                                                                                        atomicReference1111118.set(cVar);
                                                                                    }
                                                                                    Unit unit1111117 = Unit.f64582a;
                                                                                    r11 = r12;
                                                                                }
                                                                            }
                                                                        }
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return enumC18475a;
                            }
                            String str26 = "save error, state = " + c2322d.f7495w;
                            C10516c c10516c9 = c10516c8;
                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                str26 = "save error because there is already a saving playlist task in progress";
                                c10516c9 = new C10516c(new SVMediaError(SVMediaError.EnumC10513a.SavingPlaylistBusy));
                            }
                            C4060K.m6151c(Log.d(c2322d.f7479g, str26));
                            r11 = c10516c9;
                            String str27 = c2322d.f7479g;
                            SVMediaError sVMediaError4 = r11.f38411a;
                            Objects.toString(sVMediaError4 != null ? sVMediaError4.code() : null);
                            return r11;
                        case 1:
                            C10516c c10516c10 = this.f7515a;
                            C8541r.m11034b(obj);
                            c10516c2 = c10516c10;
                            String str28 = c2322d.f7479g;
                            abstractC4089a = c2322d.f7492t;
                            c10516c3 = c10516c2;
                            if (abstractC4089a != null) {
                                this.f7515a = c10516c2;
                                this.f7517c = 2;
                                c10516c3 = c10516c2;
                                if (abstractC4089a.mo6130L(this) != enumC18475a) {
                                    String str29 = c2322d.f7479g;
                                    interfaceC4124r0 = c2322d.f7493u;
                                    c10516c4 = c10516c3;
                                    if (interfaceC4124r0 != null) {
                                        this.f7515a = c10516c3;
                                        this.f7517c = 3;
                                        c10516c4 = c10516c3;
                                        if (interfaceC4124r0.mo6130L(this) != enumC18475a) {
                                            String str111123 = c2322d.f7479g;
                                            c4059j0 = c2322d.f7491s;
                                            c10516c5 = c10516c4;
                                            if (c4059j0 != null) {
                                                this.f7515a = c10516c4;
                                                this.f7517c = 4;
                                                c10516c5 = c10516c4;
                                                if (c4059j0.mo6130L(this) != enumC18475a) {
                                                    String str1111111113 = c2322d.f7479g;
                                                    C4054H.m6148g(c2322d.f7473a);
                                                    C4130u0.m6269m(c2322d.f7483k);
                                                    C4130u0.m6269m(c2322d.f7484l);
                                                    C4130u0.m6269m(c2322d.f7482j);
                                                    strMo3680d = c2322d.mo3680d();
                                                    if (strMo3680d != null) {
                                                        c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                    }
                                                    Thread.currentThread().getName();
                                                    if (!c2322d.f7476d) {
                                                        str = null;
                                                        r12 = c10516c5;
                                                        if (!c2322d.f7476d) {
                                                        }
                                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                        if (str == null) {
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r1111114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r1111114, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str1111111114 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference1111119 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference1111119.set(cVar);
                                                                }
                                                                Unit unit1111118 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                            break;
                                                        } else {
                                                            C2322d.m3658O(c2322d, arrayList);
                                                            if (c2322d.m3673T()) {
                                                                c2322d.f7485m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r1111115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r1111115, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str1111111115 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference11111110 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference11111110.set(cVar);
                                                                }
                                                                Unit unit1111119 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                        String str210 = c2322d.f7479g;
                                                        SVMediaError sVMediaError5 = r11.f38411a;
                                                        Objects.toString(sVMediaError5 != null ? sVMediaError5.code() : null);
                                                        return r11;
                                                    }
                                                    this.f7515a = c10516c5;
                                                    this.f7517c = 5;
                                                    obj = C2322d.m3657N(c2322d, this);
                                                    c10516c6 = c10516c5;
                                                    if (obj != enumC18475a) {
                                                        str = (String) obj;
                                                        r12 = c10516c6;
                                                        if (!c2322d.f7476d) {
                                                        }
                                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                        if (str == null) {
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r1111116 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r1111116, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str1111111116 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference11111111 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference11111111.set(cVar);
                                                                }
                                                                Unit unit11111110 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                            break;
                                                        } else {
                                                            C2322d.m3658O(c2322d, arrayList);
                                                            if (c2322d.m3673T()) {
                                                                c2322d.f7485m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                                            if (mediaLibraryM15114d0 != null) {
                                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            C3753g c3753gM15136r1111117 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                            this.f7515a = r12;
                                                            this.f7516b = arrayList;
                                                            this.f7517c = 6;
                                                            obj = C15515P0.m19376a(c3753gM15136r1111117, this);
                                                            if (obj != enumC18475a) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                c10516c7 = (C10516c) obj;
                                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = c10516c7;
                                                                String str1111111117 = c2322d.f7479g;
                                                                Thread.currentThread().getName();
                                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                    sVMediaError = r12.f38411a;
                                                                    if (sVMediaError != null) {
                                                                        enumC10513aCode = sVMediaError.code();
                                                                    } else {
                                                                        enumC10513aCode = null;
                                                                    }
                                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<InterfaceC2854a.c> atomicReference11111112 = c2322d.f7495w;
                                                                    if (z10) {
                                                                        cVar = InterfaceC2854a.c.SAVED;
                                                                    } else {
                                                                        cVar = InterfaceC2854a.c.IDLE;
                                                                    }
                                                                    atomicReference11111112.set(cVar);
                                                                }
                                                                Unit unit11111111 = Unit.f64582a;
                                                                r11 = r12;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                        String str211 = c2322d.f7479g;
                                                        SVMediaError sVMediaError6 = r11.f38411a;
                                                        Objects.toString(sVMediaError6 != null ? sVMediaError6.code() : null);
                                                        return r11;
                                                    }
                                                }
                                            } else {
                                                String str1111111118 = c2322d.f7479g;
                                                C4054H.m6148g(c2322d.f7473a);
                                                C4130u0.m6269m(c2322d.f7483k);
                                                C4130u0.m6269m(c2322d.f7484l);
                                                C4130u0.m6269m(c2322d.f7482j);
                                                strMo3680d = c2322d.mo3680d();
                                                if (strMo3680d != null) {
                                                    c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                }
                                                Thread.currentThread().getName();
                                                if (!c2322d.f7476d) {
                                                    str = null;
                                                    r12 = c10516c5;
                                                    if (!c2322d.f7476d) {
                                                    }
                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r1111118 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r1111118, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str1111111119 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference11111113 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference11111113.set(cVar);
                                                            }
                                                            Unit unit11111112 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        C2322d.m3658O(c2322d, arrayList);
                                                        if (c2322d.m3673T()) {
                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r1111119 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r1111119, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str11111111110 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference11111114 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference11111114.set(cVar);
                                                            }
                                                            Unit unit11111113 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str212 = c2322d.f7479g;
                                                    SVMediaError sVMediaError7 = r11.f38411a;
                                                    Objects.toString(sVMediaError7 != null ? sVMediaError7.code() : null);
                                                    return r11;
                                                }
                                                this.f7515a = c10516c5;
                                                this.f7517c = 5;
                                                obj = C2322d.m3657N(c2322d, this);
                                                c10516c6 = c10516c5;
                                                if (obj != enumC18475a) {
                                                    str = (String) obj;
                                                    r12 = c10516c6;
                                                    if (!c2322d.f7476d) {
                                                    }
                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r11111110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r11111110, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str11111111111 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference11111115 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference11111115.set(cVar);
                                                            }
                                                            Unit unit11111114 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        C2322d.m3658O(c2322d, arrayList);
                                                        if (c2322d.m3673T()) {
                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r11111111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r11111111, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str11111111112 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference11111116 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference11111116.set(cVar);
                                                            }
                                                            Unit unit11111115 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str213 = c2322d.f7479g;
                                                    SVMediaError sVMediaError8 = r11.f38411a;
                                                    Objects.toString(sVMediaError8 != null ? sVMediaError8.code() : null);
                                                    return r11;
                                                }
                                            }
                                        }
                                    } else {
                                        String str111124 = c2322d.f7479g;
                                        c4059j0 = c2322d.f7491s;
                                        c10516c5 = c10516c4;
                                        if (c4059j0 != null) {
                                            this.f7515a = c10516c4;
                                            this.f7517c = 4;
                                            c10516c5 = c10516c4;
                                            if (c4059j0.mo6130L(this) != enumC18475a) {
                                                String str11111111113 = c2322d.f7479g;
                                                C4054H.m6148g(c2322d.f7473a);
                                                C4130u0.m6269m(c2322d.f7483k);
                                                C4130u0.m6269m(c2322d.f7484l);
                                                C4130u0.m6269m(c2322d.f7482j);
                                                strMo3680d = c2322d.mo3680d();
                                                if (strMo3680d != null) {
                                                    c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                }
                                                Thread.currentThread().getName();
                                                if (!c2322d.f7476d) {
                                                    str = null;
                                                    r12 = c10516c5;
                                                    if (!c2322d.f7476d) {
                                                    }
                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r11111112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r11111112, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str11111111114 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference11111117 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference11111117.set(cVar);
                                                            }
                                                            Unit unit11111116 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        C2322d.m3658O(c2322d, arrayList);
                                                        if (c2322d.m3673T()) {
                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r11111113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r11111113, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str11111111115 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference11111118 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference11111118.set(cVar);
                                                            }
                                                            Unit unit11111117 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str214 = c2322d.f7479g;
                                                    SVMediaError sVMediaError9 = r11.f38411a;
                                                    Objects.toString(sVMediaError9 != null ? sVMediaError9.code() : null);
                                                    return r11;
                                                }
                                                this.f7515a = c10516c5;
                                                this.f7517c = 5;
                                                obj = C2322d.m3657N(c2322d, this);
                                                c10516c6 = c10516c5;
                                                if (obj != enumC18475a) {
                                                    str = (String) obj;
                                                    r12 = c10516c6;
                                                    if (!c2322d.f7476d) {
                                                    }
                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r11111114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r11111114, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str11111111116 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference11111119 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference11111119.set(cVar);
                                                            }
                                                            Unit unit11111118 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        C2322d.m3658O(c2322d, arrayList);
                                                        if (c2322d.m3673T()) {
                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r11111115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r11111115, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str11111111117 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference111111110 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference111111110.set(cVar);
                                                            }
                                                            Unit unit11111119 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str215 = c2322d.f7479g;
                                                    SVMediaError sVMediaError10 = r11.f38411a;
                                                    Objects.toString(sVMediaError10 != null ? sVMediaError10.code() : null);
                                                    return r11;
                                                }
                                            }
                                        } else {
                                            String str11111111118 = c2322d.f7479g;
                                            C4054H.m6148g(c2322d.f7473a);
                                            C4130u0.m6269m(c2322d.f7483k);
                                            C4130u0.m6269m(c2322d.f7484l);
                                            C4130u0.m6269m(c2322d.f7482j);
                                            strMo3680d = c2322d.mo3680d();
                                            if (strMo3680d != null) {
                                                c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                            }
                                            Thread.currentThread().getName();
                                            if (!c2322d.f7476d) {
                                                str = null;
                                                r12 = c10516c5;
                                                if (!c2322d.f7476d) {
                                                }
                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r11111116 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r11111116, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str11111111119 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference111111111 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference111111111.set(cVar);
                                                        }
                                                        Unit unit111111110 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    C2322d.m3658O(c2322d, arrayList);
                                                    if (c2322d.m3673T()) {
                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r11111117 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r11111117, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str111111111110 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference111111112 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference111111112.set(cVar);
                                                        }
                                                        Unit unit111111111 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str216 = c2322d.f7479g;
                                                SVMediaError sVMediaError11 = r11.f38411a;
                                                Objects.toString(sVMediaError11 != null ? sVMediaError11.code() : null);
                                                return r11;
                                            }
                                            this.f7515a = c10516c5;
                                            this.f7517c = 5;
                                            obj = C2322d.m3657N(c2322d, this);
                                            c10516c6 = c10516c5;
                                            if (obj != enumC18475a) {
                                                str = (String) obj;
                                                r12 = c10516c6;
                                                if (!c2322d.f7476d) {
                                                }
                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r11111118 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r11111118, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str111111111111 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference111111113 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference111111113.set(cVar);
                                                        }
                                                        Unit unit111111112 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    C2322d.m3658O(c2322d, arrayList);
                                                    if (c2322d.m3673T()) {
                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r11111119 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r11111119, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str111111111112 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference111111114 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference111111114.set(cVar);
                                                        }
                                                        Unit unit111111113 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str217 = c2322d.f7479g;
                                                SVMediaError sVMediaError12 = r11.f38411a;
                                                Objects.toString(sVMediaError12 != null ? sVMediaError12.code() : null);
                                                return r11;
                                            }
                                        }
                                    }
                                }
                            } else {
                                String str218 = c2322d.f7479g;
                                interfaceC4124r0 = c2322d.f7493u;
                                c10516c4 = c10516c3;
                                if (interfaceC4124r0 != null) {
                                    this.f7515a = c10516c3;
                                    this.f7517c = 3;
                                    c10516c4 = c10516c3;
                                    if (interfaceC4124r0.mo6130L(this) != enumC18475a) {
                                        String str111125 = c2322d.f7479g;
                                        c4059j0 = c2322d.f7491s;
                                        c10516c5 = c10516c4;
                                        if (c4059j0 != null) {
                                            this.f7515a = c10516c4;
                                            this.f7517c = 4;
                                            c10516c5 = c10516c4;
                                            if (c4059j0.mo6130L(this) != enumC18475a) {
                                                String str111111111113 = c2322d.f7479g;
                                                C4054H.m6148g(c2322d.f7473a);
                                                C4130u0.m6269m(c2322d.f7483k);
                                                C4130u0.m6269m(c2322d.f7484l);
                                                C4130u0.m6269m(c2322d.f7482j);
                                                strMo3680d = c2322d.mo3680d();
                                                if (strMo3680d != null) {
                                                    c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                                }
                                                Thread.currentThread().getName();
                                                if (!c2322d.f7476d) {
                                                    str = null;
                                                    r12 = c10516c5;
                                                    if (!c2322d.f7476d) {
                                                    }
                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r111111110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r111111110, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str111111111114 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference111111115 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference111111115.set(cVar);
                                                            }
                                                            Unit unit111111114 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        C2322d.m3658O(c2322d, arrayList);
                                                        if (c2322d.m3673T()) {
                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r111111111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r111111111, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str111111111115 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference111111116 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference111111116.set(cVar);
                                                            }
                                                            Unit unit111111115 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str219 = c2322d.f7479g;
                                                    SVMediaError sVMediaError13 = r11.f38411a;
                                                    Objects.toString(sVMediaError13 != null ? sVMediaError13.code() : null);
                                                    return r11;
                                                }
                                                this.f7515a = c10516c5;
                                                this.f7517c = 5;
                                                obj = C2322d.m3657N(c2322d, this);
                                                c10516c6 = c10516c5;
                                                if (obj != enumC18475a) {
                                                    str = (String) obj;
                                                    r12 = c10516c6;
                                                    if (!c2322d.f7476d) {
                                                    }
                                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r111111112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r111111112, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str111111111116 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference111111117 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference111111117.set(cVar);
                                                            }
                                                            Unit unit111111116 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        C2322d.m3658O(c2322d, arrayList);
                                                        if (c2322d.m3673T()) {
                                                            c2322d.f7485m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                                        if (mediaLibraryM15114d0 != null) {
                                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        C3753g c3753gM15136r111111113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                        this.f7515a = r12;
                                                        this.f7516b = arrayList;
                                                        this.f7517c = 6;
                                                        obj = C15515P0.m19376a(c3753gM15136r111111113, this);
                                                        if (obj != enumC18475a) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            c10516c7 = (C10516c) obj;
                                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = c10516c7;
                                                            String str111111111117 = c2322d.f7479g;
                                                            Thread.currentThread().getName();
                                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                                sVMediaError = r12.f38411a;
                                                                if (sVMediaError != null) {
                                                                    enumC10513aCode = sVMediaError.code();
                                                                } else {
                                                                    enumC10513aCode = null;
                                                                }
                                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<InterfaceC2854a.c> atomicReference111111118 = c2322d.f7495w;
                                                                if (z10) {
                                                                    cVar = InterfaceC2854a.c.SAVED;
                                                                } else {
                                                                    cVar = InterfaceC2854a.c.IDLE;
                                                                }
                                                                atomicReference111111118.set(cVar);
                                                            }
                                                            Unit unit111111117 = Unit.f64582a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str2110 = c2322d.f7479g;
                                                    SVMediaError sVMediaError14 = r11.f38411a;
                                                    Objects.toString(sVMediaError14 != null ? sVMediaError14.code() : null);
                                                    return r11;
                                                }
                                            }
                                        } else {
                                            String str111111111118 = c2322d.f7479g;
                                            C4054H.m6148g(c2322d.f7473a);
                                            C4130u0.m6269m(c2322d.f7483k);
                                            C4130u0.m6269m(c2322d.f7484l);
                                            C4130u0.m6269m(c2322d.f7482j);
                                            strMo3680d = c2322d.mo3680d();
                                            if (strMo3680d != null) {
                                                c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                            }
                                            Thread.currentThread().getName();
                                            if (!c2322d.f7476d) {
                                                str = null;
                                                r12 = c10516c5;
                                                if (!c2322d.f7476d) {
                                                }
                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r111111114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r111111114, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str111111111119 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference111111119 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference111111119.set(cVar);
                                                        }
                                                        Unit unit111111118 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    C2322d.m3658O(c2322d, arrayList);
                                                    if (c2322d.m3673T()) {
                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r111111115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r111111115, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str1111111111110 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111110 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference1111111110.set(cVar);
                                                        }
                                                        Unit unit111111119 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2111 = c2322d.f7479g;
                                                SVMediaError sVMediaError15 = r11.f38411a;
                                                Objects.toString(sVMediaError15 != null ? sVMediaError15.code() : null);
                                                return r11;
                                            }
                                            this.f7515a = c10516c5;
                                            this.f7517c = 5;
                                            obj = C2322d.m3657N(c2322d, this);
                                            c10516c6 = c10516c5;
                                            if (obj != enumC18475a) {
                                                str = (String) obj;
                                                r12 = c10516c6;
                                                if (!c2322d.f7476d) {
                                                }
                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r111111116 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r111111116, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str1111111111111 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111111 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference1111111111.set(cVar);
                                                        }
                                                        Unit unit1111111110 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    C2322d.m3658O(c2322d, arrayList);
                                                    if (c2322d.m3673T()) {
                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r111111117 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r111111117, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str1111111111112 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111112 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference1111111112.set(cVar);
                                                        }
                                                        Unit unit1111111111 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2112 = c2322d.f7479g;
                                                SVMediaError sVMediaError16 = r11.f38411a;
                                                Objects.toString(sVMediaError16 != null ? sVMediaError16.code() : null);
                                                return r11;
                                            }
                                        }
                                    }
                                } else {
                                    String str111126 = c2322d.f7479g;
                                    c4059j0 = c2322d.f7491s;
                                    c10516c5 = c10516c4;
                                    if (c4059j0 != null) {
                                        this.f7515a = c10516c4;
                                        this.f7517c = 4;
                                        c10516c5 = c10516c4;
                                        if (c4059j0.mo6130L(this) != enumC18475a) {
                                            String str1111111111113 = c2322d.f7479g;
                                            C4054H.m6148g(c2322d.f7473a);
                                            C4130u0.m6269m(c2322d.f7483k);
                                            C4130u0.m6269m(c2322d.f7484l);
                                            C4130u0.m6269m(c2322d.f7482j);
                                            strMo3680d = c2322d.mo3680d();
                                            if (strMo3680d != null) {
                                                c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                            }
                                            Thread.currentThread().getName();
                                            if (!c2322d.f7476d) {
                                                str = null;
                                                r12 = c10516c5;
                                                if (!c2322d.f7476d) {
                                                }
                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r111111118 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r111111118, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str1111111111114 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111113 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference1111111113.set(cVar);
                                                        }
                                                        Unit unit1111111112 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    C2322d.m3658O(c2322d, arrayList);
                                                    if (c2322d.m3673T()) {
                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r111111119 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r111111119, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str1111111111115 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111114 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference1111111114.set(cVar);
                                                        }
                                                        Unit unit1111111113 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2113 = c2322d.f7479g;
                                                SVMediaError sVMediaError17 = r11.f38411a;
                                                Objects.toString(sVMediaError17 != null ? sVMediaError17.code() : null);
                                                return r11;
                                            }
                                            this.f7515a = c10516c5;
                                            this.f7517c = 5;
                                            obj = C2322d.m3657N(c2322d, this);
                                            c10516c6 = c10516c5;
                                            if (obj != enumC18475a) {
                                                str = (String) obj;
                                                r12 = c10516c6;
                                                if (!c2322d.f7476d) {
                                                }
                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r1111111110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r1111111110, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str1111111111116 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111115 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference1111111115.set(cVar);
                                                        }
                                                        Unit unit1111111114 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    C2322d.m3658O(c2322d, arrayList);
                                                    if (c2322d.m3673T()) {
                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r1111111111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r1111111111, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str1111111111117 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111116 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference1111111116.set(cVar);
                                                        }
                                                        Unit unit1111111115 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2114 = c2322d.f7479g;
                                                SVMediaError sVMediaError18 = r11.f38411a;
                                                Objects.toString(sVMediaError18 != null ? sVMediaError18.code() : null);
                                                return r11;
                                            }
                                        }
                                    } else {
                                        String str1111111111118 = c2322d.f7479g;
                                        C4054H.m6148g(c2322d.f7473a);
                                        C4130u0.m6269m(c2322d.f7483k);
                                        C4130u0.m6269m(c2322d.f7484l);
                                        C4130u0.m6269m(c2322d.f7482j);
                                        strMo3680d = c2322d.mo3680d();
                                        if (strMo3680d != null) {
                                            c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                        }
                                        Thread.currentThread().getName();
                                        if (!c2322d.f7476d) {
                                            str = null;
                                            r12 = c10516c5;
                                            if (!c2322d.f7476d) {
                                            }
                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r1111111112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r1111111112, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str1111111111119 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference1111111117 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference1111111117.set(cVar);
                                                    }
                                                    Unit unit1111111116 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                C2322d.m3658O(c2322d, arrayList);
                                                if (c2322d.m3673T()) {
                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r1111111113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r1111111113, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str11111111111110 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference1111111118 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference1111111118.set(cVar);
                                                    }
                                                    Unit unit1111111117 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str2115 = c2322d.f7479g;
                                            SVMediaError sVMediaError19 = r11.f38411a;
                                            Objects.toString(sVMediaError19 != null ? sVMediaError19.code() : null);
                                            return r11;
                                        }
                                        this.f7515a = c10516c5;
                                        this.f7517c = 5;
                                        obj = C2322d.m3657N(c2322d, this);
                                        c10516c6 = c10516c5;
                                        if (obj != enumC18475a) {
                                            str = (String) obj;
                                            r12 = c10516c6;
                                            if (!c2322d.f7476d) {
                                            }
                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r1111111114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r1111111114, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str11111111111111 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference1111111119 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference1111111119.set(cVar);
                                                    }
                                                    Unit unit1111111118 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                C2322d.m3658O(c2322d, arrayList);
                                                if (c2322d.m3673T()) {
                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r1111111115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r1111111115, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str11111111111112 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference11111111110 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference11111111110.set(cVar);
                                                    }
                                                    Unit unit1111111119 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str2116 = c2322d.f7479g;
                                            SVMediaError sVMediaError110 = r11.f38411a;
                                            Objects.toString(sVMediaError110 != null ? sVMediaError110.code() : null);
                                            return r11;
                                        }
                                    }
                                }
                            }
                            return enumC18475a;
                        case 2:
                            C10516c c10516c11 = this.f7515a;
                            C8541r.m11034b(obj);
                            c10516c3 = c10516c11;
                            String str2117 = c2322d.f7479g;
                            interfaceC4124r0 = c2322d.f7493u;
                            c10516c4 = c10516c3;
                            if (interfaceC4124r0 != null) {
                                this.f7515a = c10516c3;
                                this.f7517c = 3;
                                c10516c4 = c10516c3;
                                if (interfaceC4124r0.mo6130L(this) != enumC18475a) {
                                    String str111127 = c2322d.f7479g;
                                    c4059j0 = c2322d.f7491s;
                                    c10516c5 = c10516c4;
                                    if (c4059j0 != null) {
                                        this.f7515a = c10516c4;
                                        this.f7517c = 4;
                                        c10516c5 = c10516c4;
                                        if (c4059j0.mo6130L(this) != enumC18475a) {
                                            String str11111111111113 = c2322d.f7479g;
                                            C4054H.m6148g(c2322d.f7473a);
                                            C4130u0.m6269m(c2322d.f7483k);
                                            C4130u0.m6269m(c2322d.f7484l);
                                            C4130u0.m6269m(c2322d.f7482j);
                                            strMo3680d = c2322d.mo3680d();
                                            if (strMo3680d != null) {
                                                c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                            }
                                            Thread.currentThread().getName();
                                            if (!c2322d.f7476d) {
                                                str = null;
                                                r12 = c10516c5;
                                                if (!c2322d.f7476d) {
                                                }
                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r1111111116 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r1111111116, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str11111111111114 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference11111111111 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference11111111111.set(cVar);
                                                        }
                                                        Unit unit11111111110 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    C2322d.m3658O(c2322d, arrayList);
                                                    if (c2322d.m3673T()) {
                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r1111111117 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r1111111117, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str11111111111115 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference11111111112 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference11111111112.set(cVar);
                                                        }
                                                        Unit unit11111111111 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2118 = c2322d.f7479g;
                                                SVMediaError sVMediaError111 = r11.f38411a;
                                                Objects.toString(sVMediaError111 != null ? sVMediaError111.code() : null);
                                                return r11;
                                            }
                                            this.f7515a = c10516c5;
                                            this.f7517c = 5;
                                            obj = C2322d.m3657N(c2322d, this);
                                            c10516c6 = c10516c5;
                                            if (obj != enumC18475a) {
                                                str = (String) obj;
                                                r12 = c10516c6;
                                                if (!c2322d.f7476d) {
                                                }
                                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r1111111118 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r1111111118, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str11111111111116 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference11111111113 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference11111111113.set(cVar);
                                                        }
                                                        Unit unit11111111112 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    C2322d.m3658O(c2322d, arrayList);
                                                    if (c2322d.m3673T()) {
                                                        c2322d.f7485m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                                    if (mediaLibraryM15114d0 != null) {
                                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    C3753g c3753gM15136r1111111119 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                    this.f7515a = r12;
                                                    this.f7516b = arrayList;
                                                    this.f7517c = 6;
                                                    obj = C15515P0.m19376a(c3753gM15136r1111111119, this);
                                                    if (obj != enumC18475a) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        c10516c7 = (C10516c) obj;
                                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = c10516c7;
                                                        String str11111111111117 = c2322d.f7479g;
                                                        Thread.currentThread().getName();
                                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                            sVMediaError = r12.f38411a;
                                                            if (sVMediaError != null) {
                                                                enumC10513aCode = sVMediaError.code();
                                                            } else {
                                                                enumC10513aCode = null;
                                                            }
                                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<InterfaceC2854a.c> atomicReference11111111114 = c2322d.f7495w;
                                                            if (z10) {
                                                                cVar = InterfaceC2854a.c.SAVED;
                                                            } else {
                                                                cVar = InterfaceC2854a.c.IDLE;
                                                            }
                                                            atomicReference11111111114.set(cVar);
                                                        }
                                                        Unit unit11111111113 = Unit.f64582a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2119 = c2322d.f7479g;
                                                SVMediaError sVMediaError112 = r11.f38411a;
                                                Objects.toString(sVMediaError112 != null ? sVMediaError112.code() : null);
                                                return r11;
                                            }
                                        }
                                    } else {
                                        String str11111111111118 = c2322d.f7479g;
                                        C4054H.m6148g(c2322d.f7473a);
                                        C4130u0.m6269m(c2322d.f7483k);
                                        C4130u0.m6269m(c2322d.f7484l);
                                        C4130u0.m6269m(c2322d.f7482j);
                                        strMo3680d = c2322d.mo3680d();
                                        if (strMo3680d != null) {
                                            c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                        }
                                        Thread.currentThread().getName();
                                        if (!c2322d.f7476d) {
                                            str = null;
                                            r12 = c10516c5;
                                            if (!c2322d.f7476d) {
                                            }
                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r11111111110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r11111111110, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str11111111111119 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference11111111115 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference11111111115.set(cVar);
                                                    }
                                                    Unit unit11111111114 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                C2322d.m3658O(c2322d, arrayList);
                                                if (c2322d.m3673T()) {
                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r11111111111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r11111111111, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str111111111111110 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference11111111116 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference11111111116.set(cVar);
                                                    }
                                                    Unit unit11111111115 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str21110 = c2322d.f7479g;
                                            SVMediaError sVMediaError113 = r11.f38411a;
                                            Objects.toString(sVMediaError113 != null ? sVMediaError113.code() : null);
                                            return r11;
                                        }
                                        this.f7515a = c10516c5;
                                        this.f7517c = 5;
                                        obj = C2322d.m3657N(c2322d, this);
                                        c10516c6 = c10516c5;
                                        if (obj != enumC18475a) {
                                            str = (String) obj;
                                            r12 = c10516c6;
                                            if (!c2322d.f7476d) {
                                            }
                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r11111111112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r11111111112, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str111111111111111 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference11111111117 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference11111111117.set(cVar);
                                                    }
                                                    Unit unit11111111116 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                C2322d.m3658O(c2322d, arrayList);
                                                if (c2322d.m3673T()) {
                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r11111111113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r11111111113, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str111111111111112 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference11111111118 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference11111111118.set(cVar);
                                                    }
                                                    Unit unit11111111117 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str21111 = c2322d.f7479g;
                                            SVMediaError sVMediaError114 = r11.f38411a;
                                            Objects.toString(sVMediaError114 != null ? sVMediaError114.code() : null);
                                            return r11;
                                        }
                                    }
                                }
                            } else {
                                String str111128 = c2322d.f7479g;
                                c4059j0 = c2322d.f7491s;
                                c10516c5 = c10516c4;
                                if (c4059j0 != null) {
                                    this.f7515a = c10516c4;
                                    this.f7517c = 4;
                                    c10516c5 = c10516c4;
                                    if (c4059j0.mo6130L(this) != enumC18475a) {
                                        String str111111111111113 = c2322d.f7479g;
                                        C4054H.m6148g(c2322d.f7473a);
                                        C4130u0.m6269m(c2322d.f7483k);
                                        C4130u0.m6269m(c2322d.f7484l);
                                        C4130u0.m6269m(c2322d.f7482j);
                                        strMo3680d = c2322d.mo3680d();
                                        if (strMo3680d != null) {
                                            c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                        }
                                        Thread.currentThread().getName();
                                        if (!c2322d.f7476d) {
                                            str = null;
                                            r12 = c10516c5;
                                            if (!c2322d.f7476d) {
                                            }
                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r11111111114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r11111111114, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str111111111111114 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference11111111119 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference11111111119.set(cVar);
                                                    }
                                                    Unit unit11111111118 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                C2322d.m3658O(c2322d, arrayList);
                                                if (c2322d.m3673T()) {
                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r11111111115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r11111111115, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str111111111111115 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference111111111110 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference111111111110.set(cVar);
                                                    }
                                                    Unit unit11111111119 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str21112 = c2322d.f7479g;
                                            SVMediaError sVMediaError115 = r11.f38411a;
                                            Objects.toString(sVMediaError115 != null ? sVMediaError115.code() : null);
                                            return r11;
                                        }
                                        this.f7515a = c10516c5;
                                        this.f7517c = 5;
                                        obj = C2322d.m3657N(c2322d, this);
                                        c10516c6 = c10516c5;
                                        if (obj != enumC18475a) {
                                            str = (String) obj;
                                            r12 = c10516c6;
                                            if (!c2322d.f7476d) {
                                            }
                                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r11111111116 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r11111111116, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str111111111111116 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference111111111111 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference111111111111.set(cVar);
                                                    }
                                                    Unit unit111111111110 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                C2322d.m3658O(c2322d, arrayList);
                                                if (c2322d.m3673T()) {
                                                    c2322d.f7485m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                                if (mediaLibraryM15114d0 != null) {
                                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                                }
                                                C3753g c3753gM15136r11111111117 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                                this.f7515a = r12;
                                                this.f7516b = arrayList;
                                                this.f7517c = 6;
                                                obj = C15515P0.m19376a(c3753gM15136r11111111117, this);
                                                if (obj != enumC18475a) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    c10516c7 = (C10516c) obj;
                                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = c10516c7;
                                                    String str111111111111117 = c2322d.f7479g;
                                                    Thread.currentThread().getName();
                                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                        sVMediaError = r12.f38411a;
                                                        if (sVMediaError != null) {
                                                            enumC10513aCode = sVMediaError.code();
                                                        } else {
                                                            enumC10513aCode = null;
                                                        }
                                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<InterfaceC2854a.c> atomicReference111111111112 = c2322d.f7495w;
                                                        if (z10) {
                                                            cVar = InterfaceC2854a.c.SAVED;
                                                        } else {
                                                            cVar = InterfaceC2854a.c.IDLE;
                                                        }
                                                        atomicReference111111111112.set(cVar);
                                                    }
                                                    Unit unit111111111111 = Unit.f64582a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str21113 = c2322d.f7479g;
                                            SVMediaError sVMediaError116 = r11.f38411a;
                                            Objects.toString(sVMediaError116 != null ? sVMediaError116.code() : null);
                                            return r11;
                                        }
                                    }
                                } else {
                                    String str111111111111118 = c2322d.f7479g;
                                    C4054H.m6148g(c2322d.f7473a);
                                    C4130u0.m6269m(c2322d.f7483k);
                                    C4130u0.m6269m(c2322d.f7484l);
                                    C4130u0.m6269m(c2322d.f7482j);
                                    strMo3680d = c2322d.mo3680d();
                                    if (strMo3680d != null) {
                                        c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                    }
                                    Thread.currentThread().getName();
                                    if (!c2322d.f7476d) {
                                        str = null;
                                        r12 = c10516c5;
                                        if (!c2322d.f7476d) {
                                        }
                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                        if (str == null) {
                                            arrayList.size();
                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                            if (mediaLibraryM15114d0 != null) {
                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                            }
                                            C3753g c3753gM15136r11111111118 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                            this.f7515a = r12;
                                            this.f7516b = arrayList;
                                            this.f7517c = 6;
                                            obj = C15515P0.m19376a(c3753gM15136r11111111118, this);
                                            if (obj != enumC18475a) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                c10516c7 = (C10516c) obj;
                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = c10516c7;
                                                String str111111111111119 = c2322d.f7479g;
                                                Thread.currentThread().getName();
                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                    sVMediaError = r12.f38411a;
                                                    if (sVMediaError != null) {
                                                        enumC10513aCode = sVMediaError.code();
                                                    } else {
                                                        enumC10513aCode = null;
                                                    }
                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<InterfaceC2854a.c> atomicReference111111111113 = c2322d.f7495w;
                                                    if (z10) {
                                                        cVar = InterfaceC2854a.c.SAVED;
                                                    } else {
                                                        cVar = InterfaceC2854a.c.IDLE;
                                                    }
                                                    atomicReference111111111113.set(cVar);
                                                }
                                                Unit unit111111111112 = Unit.f64582a;
                                                r11 = r12;
                                            }
                                            break;
                                        } else {
                                            C2322d.m3658O(c2322d, arrayList);
                                            if (c2322d.m3673T()) {
                                                c2322d.f7485m.get().setSocialProfileID(str);
                                            }
                                            arrayList.size();
                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                            if (mediaLibraryM15114d0 != null) {
                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                            }
                                            C3753g c3753gM15136r11111111119 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                            this.f7515a = r12;
                                            this.f7516b = arrayList;
                                            this.f7517c = 6;
                                            obj = C15515P0.m19376a(c3753gM15136r11111111119, this);
                                            if (obj != enumC18475a) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                c10516c7 = (C10516c) obj;
                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = c10516c7;
                                                String str1111111111111110 = c2322d.f7479g;
                                                Thread.currentThread().getName();
                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                    sVMediaError = r12.f38411a;
                                                    if (sVMediaError != null) {
                                                        enumC10513aCode = sVMediaError.code();
                                                    } else {
                                                        enumC10513aCode = null;
                                                    }
                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<InterfaceC2854a.c> atomicReference111111111114 = c2322d.f7495w;
                                                    if (z10) {
                                                        cVar = InterfaceC2854a.c.SAVED;
                                                    } else {
                                                        cVar = InterfaceC2854a.c.IDLE;
                                                    }
                                                    atomicReference111111111114.set(cVar);
                                                }
                                                Unit unit111111111113 = Unit.f64582a;
                                                r11 = r12;
                                            }
                                            break;
                                            break;
                                        }
                                        String str21114 = c2322d.f7479g;
                                        SVMediaError sVMediaError117 = r11.f38411a;
                                        Objects.toString(sVMediaError117 != null ? sVMediaError117.code() : null);
                                        return r11;
                                    }
                                    this.f7515a = c10516c5;
                                    this.f7517c = 5;
                                    obj = C2322d.m3657N(c2322d, this);
                                    c10516c6 = c10516c5;
                                    if (obj != enumC18475a) {
                                        str = (String) obj;
                                        r12 = c10516c6;
                                        if (!c2322d.f7476d) {
                                        }
                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                        if (str == null) {
                                            arrayList.size();
                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                            if (mediaLibraryM15114d0 != null) {
                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                            }
                                            C3753g c3753gM15136r111111111110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                            this.f7515a = r12;
                                            this.f7516b = arrayList;
                                            this.f7517c = 6;
                                            obj = C15515P0.m19376a(c3753gM15136r111111111110, this);
                                            if (obj != enumC18475a) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                c10516c7 = (C10516c) obj;
                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = c10516c7;
                                                String str1111111111111111 = c2322d.f7479g;
                                                Thread.currentThread().getName();
                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                    sVMediaError = r12.f38411a;
                                                    if (sVMediaError != null) {
                                                        enumC10513aCode = sVMediaError.code();
                                                    } else {
                                                        enumC10513aCode = null;
                                                    }
                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<InterfaceC2854a.c> atomicReference111111111115 = c2322d.f7495w;
                                                    if (z10) {
                                                        cVar = InterfaceC2854a.c.SAVED;
                                                    } else {
                                                        cVar = InterfaceC2854a.c.IDLE;
                                                    }
                                                    atomicReference111111111115.set(cVar);
                                                }
                                                Unit unit111111111114 = Unit.f64582a;
                                                r11 = r12;
                                            }
                                            break;
                                        } else {
                                            C2322d.m3658O(c2322d, arrayList);
                                            if (c2322d.m3673T()) {
                                                c2322d.f7485m.get().setSocialProfileID(str);
                                            }
                                            arrayList.size();
                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                            if (mediaLibraryM15114d0 != null) {
                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                            }
                                            C3753g c3753gM15136r111111111111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                            this.f7515a = r12;
                                            this.f7516b = arrayList;
                                            this.f7517c = 6;
                                            obj = C15515P0.m19376a(c3753gM15136r111111111111, this);
                                            if (obj != enumC18475a) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                c10516c7 = (C10516c) obj;
                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = c10516c7;
                                                String str1111111111111112 = c2322d.f7479g;
                                                Thread.currentThread().getName();
                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                    sVMediaError = r12.f38411a;
                                                    if (sVMediaError != null) {
                                                        enumC10513aCode = sVMediaError.code();
                                                    } else {
                                                        enumC10513aCode = null;
                                                    }
                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<InterfaceC2854a.c> atomicReference111111111116 = c2322d.f7495w;
                                                    if (z10) {
                                                        cVar = InterfaceC2854a.c.SAVED;
                                                    } else {
                                                        cVar = InterfaceC2854a.c.IDLE;
                                                    }
                                                    atomicReference111111111116.set(cVar);
                                                }
                                                Unit unit111111111115 = Unit.f64582a;
                                                r11 = r12;
                                            }
                                            break;
                                            break;
                                        }
                                        String str21115 = c2322d.f7479g;
                                        SVMediaError sVMediaError118 = r11.f38411a;
                                        Objects.toString(sVMediaError118 != null ? sVMediaError118.code() : null);
                                        return r11;
                                    }
                                }
                            }
                            return enumC18475a;
                        case 3:
                            C10516c c10516c12 = this.f7515a;
                            C8541r.m11034b(obj);
                            c10516c4 = c10516c12;
                            String str111129 = c2322d.f7479g;
                            c4059j0 = c2322d.f7491s;
                            c10516c5 = c10516c4;
                            if (c4059j0 != null) {
                                this.f7515a = c10516c4;
                                this.f7517c = 4;
                                c10516c5 = c10516c4;
                                if (c4059j0.mo6130L(this) != enumC18475a) {
                                    String str1111111111111113 = c2322d.f7479g;
                                    C4054H.m6148g(c2322d.f7473a);
                                    C4130u0.m6269m(c2322d.f7483k);
                                    C4130u0.m6269m(c2322d.f7484l);
                                    C4130u0.m6269m(c2322d.f7482j);
                                    strMo3680d = c2322d.mo3680d();
                                    if (strMo3680d != null) {
                                        c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                    }
                                    Thread.currentThread().getName();
                                    if (!c2322d.f7476d) {
                                        str = null;
                                        r12 = c10516c5;
                                        if (!c2322d.f7476d) {
                                        }
                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                        if (str == null) {
                                            arrayList.size();
                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                            if (mediaLibraryM15114d0 != null) {
                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                            }
                                            C3753g c3753gM15136r111111111112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                            this.f7515a = r12;
                                            this.f7516b = arrayList;
                                            this.f7517c = 6;
                                            obj = C15515P0.m19376a(c3753gM15136r111111111112, this);
                                            if (obj != enumC18475a) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                c10516c7 = (C10516c) obj;
                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = c10516c7;
                                                String str1111111111111114 = c2322d.f7479g;
                                                Thread.currentThread().getName();
                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                    sVMediaError = r12.f38411a;
                                                    if (sVMediaError != null) {
                                                        enumC10513aCode = sVMediaError.code();
                                                    } else {
                                                        enumC10513aCode = null;
                                                    }
                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<InterfaceC2854a.c> atomicReference111111111117 = c2322d.f7495w;
                                                    if (z10) {
                                                        cVar = InterfaceC2854a.c.SAVED;
                                                    } else {
                                                        cVar = InterfaceC2854a.c.IDLE;
                                                    }
                                                    atomicReference111111111117.set(cVar);
                                                }
                                                Unit unit111111111116 = Unit.f64582a;
                                                r11 = r12;
                                            }
                                            break;
                                        } else {
                                            C2322d.m3658O(c2322d, arrayList);
                                            if (c2322d.m3673T()) {
                                                c2322d.f7485m.get().setSocialProfileID(str);
                                            }
                                            arrayList.size();
                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                            if (mediaLibraryM15114d0 != null) {
                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                            }
                                            C3753g c3753gM15136r111111111113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                            this.f7515a = r12;
                                            this.f7516b = arrayList;
                                            this.f7517c = 6;
                                            obj = C15515P0.m19376a(c3753gM15136r111111111113, this);
                                            if (obj != enumC18475a) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                c10516c7 = (C10516c) obj;
                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = c10516c7;
                                                String str1111111111111115 = c2322d.f7479g;
                                                Thread.currentThread().getName();
                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                    sVMediaError = r12.f38411a;
                                                    if (sVMediaError != null) {
                                                        enumC10513aCode = sVMediaError.code();
                                                    } else {
                                                        enumC10513aCode = null;
                                                    }
                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<InterfaceC2854a.c> atomicReference111111111118 = c2322d.f7495w;
                                                    if (z10) {
                                                        cVar = InterfaceC2854a.c.SAVED;
                                                    } else {
                                                        cVar = InterfaceC2854a.c.IDLE;
                                                    }
                                                    atomicReference111111111118.set(cVar);
                                                }
                                                Unit unit111111111117 = Unit.f64582a;
                                                r11 = r12;
                                            }
                                            break;
                                            break;
                                        }
                                        String str21116 = c2322d.f7479g;
                                        SVMediaError sVMediaError119 = r11.f38411a;
                                        Objects.toString(sVMediaError119 != null ? sVMediaError119.code() : null);
                                        return r11;
                                    }
                                    this.f7515a = c10516c5;
                                    this.f7517c = 5;
                                    obj = C2322d.m3657N(c2322d, this);
                                    c10516c6 = c10516c5;
                                    if (obj != enumC18475a) {
                                        str = (String) obj;
                                        r12 = c10516c6;
                                        if (!c2322d.f7476d) {
                                        }
                                        arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                        if (str == null) {
                                            arrayList.size();
                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                            if (mediaLibraryM15114d0 != null) {
                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                            }
                                            C3753g c3753gM15136r111111111114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                            this.f7515a = r12;
                                            this.f7516b = arrayList;
                                            this.f7517c = 6;
                                            obj = C15515P0.m19376a(c3753gM15136r111111111114, this);
                                            if (obj != enumC18475a) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                c10516c7 = (C10516c) obj;
                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = c10516c7;
                                                String str1111111111111116 = c2322d.f7479g;
                                                Thread.currentThread().getName();
                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                    sVMediaError = r12.f38411a;
                                                    if (sVMediaError != null) {
                                                        enumC10513aCode = sVMediaError.code();
                                                    } else {
                                                        enumC10513aCode = null;
                                                    }
                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<InterfaceC2854a.c> atomicReference111111111119 = c2322d.f7495w;
                                                    if (z10) {
                                                        cVar = InterfaceC2854a.c.SAVED;
                                                    } else {
                                                        cVar = InterfaceC2854a.c.IDLE;
                                                    }
                                                    atomicReference111111111119.set(cVar);
                                                }
                                                Unit unit111111111118 = Unit.f64582a;
                                                r11 = r12;
                                            }
                                            break;
                                        } else {
                                            C2322d.m3658O(c2322d, arrayList);
                                            if (c2322d.m3673T()) {
                                                c2322d.f7485m.get().setSocialProfileID(str);
                                            }
                                            arrayList.size();
                                            mediaLibraryM15114d0 = C10503a.m15114d0();
                                            if (mediaLibraryM15114d0 != null) {
                                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                            }
                                            C3753g c3753gM15136r111111111115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                            this.f7515a = r12;
                                            this.f7516b = arrayList;
                                            this.f7517c = 6;
                                            obj = C15515P0.m19376a(c3753gM15136r111111111115, this);
                                            if (obj != enumC18475a) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                c10516c7 = (C10516c) obj;
                                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = c10516c7;
                                                String str1111111111111117 = c2322d.f7479g;
                                                Thread.currentThread().getName();
                                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                    sVMediaError = r12.f38411a;
                                                    if (sVMediaError != null) {
                                                        enumC10513aCode = sVMediaError.code();
                                                    } else {
                                                        enumC10513aCode = null;
                                                    }
                                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<InterfaceC2854a.c> atomicReference1111111111110 = c2322d.f7495w;
                                                    if (z10) {
                                                        cVar = InterfaceC2854a.c.SAVED;
                                                    } else {
                                                        cVar = InterfaceC2854a.c.IDLE;
                                                    }
                                                    atomicReference1111111111110.set(cVar);
                                                }
                                                Unit unit111111111119 = Unit.f64582a;
                                                r11 = r12;
                                            }
                                            break;
                                            break;
                                        }
                                        String str21117 = c2322d.f7479g;
                                        SVMediaError sVMediaError1110 = r11.f38411a;
                                        Objects.toString(sVMediaError1110 != null ? sVMediaError1110.code() : null);
                                        return r11;
                                    }
                                }
                            } else {
                                String str1111111111111118 = c2322d.f7479g;
                                C4054H.m6148g(c2322d.f7473a);
                                C4130u0.m6269m(c2322d.f7483k);
                                C4130u0.m6269m(c2322d.f7484l);
                                C4130u0.m6269m(c2322d.f7482j);
                                strMo3680d = c2322d.mo3680d();
                                if (strMo3680d != null) {
                                    c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                                }
                                Thread.currentThread().getName();
                                if (!c2322d.f7476d) {
                                    str = null;
                                    r12 = c10516c5;
                                    if (!c2322d.f7476d) {
                                    }
                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                    if (str == null) {
                                        arrayList.size();
                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                        if (mediaLibraryM15114d0 != null) {
                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                        }
                                        C3753g c3753gM15136r111111111116 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                        this.f7515a = r12;
                                        this.f7516b = arrayList;
                                        this.f7517c = 6;
                                        obj = C15515P0.m19376a(c3753gM15136r111111111116, this);
                                        if (obj != enumC18475a) {
                                            r10 = r12;
                                            arrayList2 = arrayList;
                                            c10516c7 = (C10516c) obj;
                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                            r12 = c10516c7;
                                            String str1111111111111119 = c2322d.f7479g;
                                            Thread.currentThread().getName();
                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                sVMediaError = r12.f38411a;
                                                if (sVMediaError != null) {
                                                    enumC10513aCode = sVMediaError.code();
                                                } else {
                                                    enumC10513aCode = null;
                                                }
                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                    z10 = false;
                                                }
                                                AtomicReference<InterfaceC2854a.c> atomicReference1111111111111 = c2322d.f7495w;
                                                if (z10) {
                                                    cVar = InterfaceC2854a.c.SAVED;
                                                } else {
                                                    cVar = InterfaceC2854a.c.IDLE;
                                                }
                                                atomicReference1111111111111.set(cVar);
                                            }
                                            Unit unit1111111111110 = Unit.f64582a;
                                            r11 = r12;
                                        }
                                        break;
                                    } else {
                                        C2322d.m3658O(c2322d, arrayList);
                                        if (c2322d.m3673T()) {
                                            c2322d.f7485m.get().setSocialProfileID(str);
                                        }
                                        arrayList.size();
                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                        if (mediaLibraryM15114d0 != null) {
                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                        }
                                        C3753g c3753gM15136r111111111117 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                        this.f7515a = r12;
                                        this.f7516b = arrayList;
                                        this.f7517c = 6;
                                        obj = C15515P0.m19376a(c3753gM15136r111111111117, this);
                                        if (obj != enumC18475a) {
                                            r10 = r12;
                                            arrayList2 = arrayList;
                                            c10516c7 = (C10516c) obj;
                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                            r12 = c10516c7;
                                            String str11111111111111110 = c2322d.f7479g;
                                            Thread.currentThread().getName();
                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                sVMediaError = r12.f38411a;
                                                if (sVMediaError != null) {
                                                    enumC10513aCode = sVMediaError.code();
                                                } else {
                                                    enumC10513aCode = null;
                                                }
                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                    z10 = false;
                                                }
                                                AtomicReference<InterfaceC2854a.c> atomicReference1111111111112 = c2322d.f7495w;
                                                if (z10) {
                                                    cVar = InterfaceC2854a.c.SAVED;
                                                } else {
                                                    cVar = InterfaceC2854a.c.IDLE;
                                                }
                                                atomicReference1111111111112.set(cVar);
                                            }
                                            Unit unit1111111111111 = Unit.f64582a;
                                            r11 = r12;
                                        }
                                        break;
                                        break;
                                    }
                                    String str21118 = c2322d.f7479g;
                                    SVMediaError sVMediaError1111 = r11.f38411a;
                                    Objects.toString(sVMediaError1111 != null ? sVMediaError1111.code() : null);
                                    return r11;
                                }
                                this.f7515a = c10516c5;
                                this.f7517c = 5;
                                obj = C2322d.m3657N(c2322d, this);
                                c10516c6 = c10516c5;
                                if (obj != enumC18475a) {
                                    str = (String) obj;
                                    r12 = c10516c6;
                                    if (!c2322d.f7476d) {
                                    }
                                    arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                    if (str == null) {
                                        arrayList.size();
                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                        if (mediaLibraryM15114d0 != null) {
                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                        }
                                        C3753g c3753gM15136r111111111118 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                        this.f7515a = r12;
                                        this.f7516b = arrayList;
                                        this.f7517c = 6;
                                        obj = C15515P0.m19376a(c3753gM15136r111111111118, this);
                                        if (obj != enumC18475a) {
                                            r10 = r12;
                                            arrayList2 = arrayList;
                                            c10516c7 = (C10516c) obj;
                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                            r12 = c10516c7;
                                            String str11111111111111111 = c2322d.f7479g;
                                            Thread.currentThread().getName();
                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                sVMediaError = r12.f38411a;
                                                if (sVMediaError != null) {
                                                    enumC10513aCode = sVMediaError.code();
                                                } else {
                                                    enumC10513aCode = null;
                                                }
                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                    z10 = false;
                                                }
                                                AtomicReference<InterfaceC2854a.c> atomicReference1111111111113 = c2322d.f7495w;
                                                if (z10) {
                                                    cVar = InterfaceC2854a.c.SAVED;
                                                } else {
                                                    cVar = InterfaceC2854a.c.IDLE;
                                                }
                                                atomicReference1111111111113.set(cVar);
                                            }
                                            Unit unit1111111111112 = Unit.f64582a;
                                            r11 = r12;
                                        }
                                        break;
                                    } else {
                                        C2322d.m3658O(c2322d, arrayList);
                                        if (c2322d.m3673T()) {
                                            c2322d.f7485m.get().setSocialProfileID(str);
                                        }
                                        arrayList.size();
                                        mediaLibraryM15114d0 = C10503a.m15114d0();
                                        if (mediaLibraryM15114d0 != null) {
                                            throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                        }
                                        C3753g c3753gM15136r111111111119 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                        this.f7515a = r12;
                                        this.f7516b = arrayList;
                                        this.f7517c = 6;
                                        obj = C15515P0.m19376a(c3753gM15136r111111111119, this);
                                        if (obj != enumC18475a) {
                                            r10 = r12;
                                            arrayList2 = arrayList;
                                            c10516c7 = (C10516c) obj;
                                            C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                            r12 = c10516c7;
                                            String str11111111111111112 = c2322d.f7479g;
                                            Thread.currentThread().getName();
                                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                                sVMediaError = r12.f38411a;
                                                if (sVMediaError != null) {
                                                    enumC10513aCode = sVMediaError.code();
                                                } else {
                                                    enumC10513aCode = null;
                                                }
                                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                    z10 = false;
                                                }
                                                AtomicReference<InterfaceC2854a.c> atomicReference1111111111114 = c2322d.f7495w;
                                                if (z10) {
                                                    cVar = InterfaceC2854a.c.SAVED;
                                                } else {
                                                    cVar = InterfaceC2854a.c.IDLE;
                                                }
                                                atomicReference1111111111114.set(cVar);
                                            }
                                            Unit unit1111111111113 = Unit.f64582a;
                                            r11 = r12;
                                        }
                                        break;
                                        break;
                                    }
                                    String str21119 = c2322d.f7479g;
                                    SVMediaError sVMediaError1112 = r11.f38411a;
                                    Objects.toString(sVMediaError1112 != null ? sVMediaError1112.code() : null);
                                    return r11;
                                }
                            }
                            return enumC18475a;
                        case 4:
                            C10516c c10516c13 = this.f7515a;
                            C8541r.m11034b(obj);
                            c10516c5 = c10516c13;
                            String str11111111111111113 = c2322d.f7479g;
                            C4054H.m6148g(c2322d.f7473a);
                            C4130u0.m6269m(c2322d.f7483k);
                            C4130u0.m6269m(c2322d.f7484l);
                            C4130u0.m6269m(c2322d.f7482j);
                            strMo3680d = c2322d.mo3680d();
                            if (strMo3680d != null) {
                                c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strMo3680d);
                            }
                            Thread.currentThread().getName();
                            if (!c2322d.f7476d) {
                                str = null;
                                r12 = c10516c5;
                                if (!c2322d.f7476d) {
                                }
                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                if (str == null) {
                                    arrayList.size();
                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                    if (mediaLibraryM15114d0 != null) {
                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                    }
                                    C3753g c3753gM15136r1111111111110 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                    this.f7515a = r12;
                                    this.f7516b = arrayList;
                                    this.f7517c = 6;
                                    obj = C15515P0.m19376a(c3753gM15136r1111111111110, this);
                                    if (obj != enumC18475a) {
                                        r10 = r12;
                                        arrayList2 = arrayList;
                                        c10516c7 = (C10516c) obj;
                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                        r12 = c10516c7;
                                        String str11111111111111114 = c2322d.f7479g;
                                        Thread.currentThread().getName();
                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                            sVMediaError = r12.f38411a;
                                            if (sVMediaError != null) {
                                                enumC10513aCode = sVMediaError.code();
                                            } else {
                                                enumC10513aCode = null;
                                            }
                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                z10 = false;
                                            }
                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111111115 = c2322d.f7495w;
                                            if (z10) {
                                                cVar = InterfaceC2854a.c.SAVED;
                                            } else {
                                                cVar = InterfaceC2854a.c.IDLE;
                                            }
                                            atomicReference1111111111115.set(cVar);
                                        }
                                        Unit unit1111111111114 = Unit.f64582a;
                                        r11 = r12;
                                    }
                                    break;
                                } else {
                                    C2322d.m3658O(c2322d, arrayList);
                                    if (c2322d.m3673T()) {
                                        c2322d.f7485m.get().setSocialProfileID(str);
                                    }
                                    arrayList.size();
                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                    if (mediaLibraryM15114d0 != null) {
                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                    }
                                    C3753g c3753gM15136r1111111111111 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                    this.f7515a = r12;
                                    this.f7516b = arrayList;
                                    this.f7517c = 6;
                                    obj = C15515P0.m19376a(c3753gM15136r1111111111111, this);
                                    if (obj != enumC18475a) {
                                        r10 = r12;
                                        arrayList2 = arrayList;
                                        c10516c7 = (C10516c) obj;
                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                        r12 = c10516c7;
                                        String str11111111111111115 = c2322d.f7479g;
                                        Thread.currentThread().getName();
                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                            sVMediaError = r12.f38411a;
                                            if (sVMediaError != null) {
                                                enumC10513aCode = sVMediaError.code();
                                            } else {
                                                enumC10513aCode = null;
                                            }
                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                z10 = false;
                                            }
                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111111116 = c2322d.f7495w;
                                            if (z10) {
                                                cVar = InterfaceC2854a.c.SAVED;
                                            } else {
                                                cVar = InterfaceC2854a.c.IDLE;
                                            }
                                            atomicReference1111111111116.set(cVar);
                                        }
                                        Unit unit1111111111115 = Unit.f64582a;
                                        r11 = r12;
                                    }
                                    break;
                                    break;
                                }
                                String str211110 = c2322d.f7479g;
                                SVMediaError sVMediaError1113 = r11.f38411a;
                                Objects.toString(sVMediaError1113 != null ? sVMediaError1113.code() : null);
                                return r11;
                            }
                            this.f7515a = c10516c5;
                            this.f7517c = 5;
                            obj = C2322d.m3657N(c2322d, this);
                            c10516c6 = c10516c5;
                            if (obj != enumC18475a) {
                                str = (String) obj;
                                r12 = c10516c6;
                                if (!c2322d.f7476d) {
                                }
                                arrayList = new ArrayList(c2322d.f7480h.m3705c());
                                if (str == null) {
                                    arrayList.size();
                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                    if (mediaLibraryM15114d0 != null) {
                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                    }
                                    C3753g c3753gM15136r1111111111112 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                    this.f7515a = r12;
                                    this.f7516b = arrayList;
                                    this.f7517c = 6;
                                    obj = C15515P0.m19376a(c3753gM15136r1111111111112, this);
                                    if (obj != enumC18475a) {
                                        r10 = r12;
                                        arrayList2 = arrayList;
                                        c10516c7 = (C10516c) obj;
                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                        r12 = c10516c7;
                                        String str11111111111111116 = c2322d.f7479g;
                                        Thread.currentThread().getName();
                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                            sVMediaError = r12.f38411a;
                                            if (sVMediaError != null) {
                                                enumC10513aCode = sVMediaError.code();
                                            } else {
                                                enumC10513aCode = null;
                                            }
                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                z10 = false;
                                            }
                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111111117 = c2322d.f7495w;
                                            if (z10) {
                                                cVar = InterfaceC2854a.c.SAVED;
                                            } else {
                                                cVar = InterfaceC2854a.c.IDLE;
                                            }
                                            atomicReference1111111111117.set(cVar);
                                        }
                                        Unit unit1111111111116 = Unit.f64582a;
                                        r11 = r12;
                                    }
                                    break;
                                } else {
                                    C2322d.m3658O(c2322d, arrayList);
                                    if (c2322d.m3673T()) {
                                        c2322d.f7485m.get().setSocialProfileID(str);
                                    }
                                    arrayList.size();
                                    mediaLibraryM15114d0 = C10503a.m15114d0();
                                    if (mediaLibraryM15114d0 != null) {
                                        throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                    }
                                    C3753g c3753gM15136r1111111111113 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                    this.f7515a = r12;
                                    this.f7516b = arrayList;
                                    this.f7517c = 6;
                                    obj = C15515P0.m19376a(c3753gM15136r1111111111113, this);
                                    if (obj != enumC18475a) {
                                        r10 = r12;
                                        arrayList2 = arrayList;
                                        c10516c7 = (C10516c) obj;
                                        C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                        r12 = c10516c7;
                                        String str11111111111111117 = c2322d.f7479g;
                                        Thread.currentThread().getName();
                                        if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                            sVMediaError = r12.f38411a;
                                            if (sVMediaError != null) {
                                                enumC10513aCode = sVMediaError.code();
                                            } else {
                                                enumC10513aCode = null;
                                            }
                                            if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                                z10 = false;
                                            }
                                            AtomicReference<InterfaceC2854a.c> atomicReference1111111111118 = c2322d.f7495w;
                                            if (z10) {
                                                cVar = InterfaceC2854a.c.SAVED;
                                            } else {
                                                cVar = InterfaceC2854a.c.IDLE;
                                            }
                                            atomicReference1111111111118.set(cVar);
                                        }
                                        Unit unit1111111111117 = Unit.f64582a;
                                        r11 = r12;
                                    }
                                    break;
                                    break;
                                }
                                String str211111 = c2322d.f7479g;
                                SVMediaError sVMediaError1114 = r11.f38411a;
                                Objects.toString(sVMediaError1114 != null ? sVMediaError1114.code() : null);
                                return r11;
                            }
                            return enumC18475a;
                        case 5:
                            C10516c c10516c14 = this.f7515a;
                            C8541r.m11034b(obj);
                            c10516c6 = c10516c14;
                            str = (String) obj;
                            r12 = c10516c6;
                            if (!c2322d.f7476d) {
                            }
                            arrayList = new ArrayList(c2322d.f7480h.m3705c());
                            if (str == null) {
                                arrayList.size();
                                mediaLibraryM15114d0 = C10503a.m15114d0();
                                if (mediaLibraryM15114d0 != null) {
                                    throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                                }
                                C3753g c3753gM15136r1111111111114 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                                this.f7515a = r12;
                                this.f7516b = arrayList;
                                this.f7517c = 6;
                                obj = C15515P0.m19376a(c3753gM15136r1111111111114, this);
                                if (obj != enumC18475a) {
                                    r10 = r12;
                                    arrayList2 = arrayList;
                                    c10516c7 = (C10516c) obj;
                                    C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                    r12 = c10516c7;
                                    String str11111111111111118 = c2322d.f7479g;
                                    Thread.currentThread().getName();
                                    if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                        sVMediaError = r12.f38411a;
                                        if (sVMediaError != null) {
                                            enumC10513aCode = sVMediaError.code();
                                        } else {
                                            enumC10513aCode = null;
                                        }
                                        if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                            z10 = false;
                                        }
                                        AtomicReference<InterfaceC2854a.c> atomicReference1111111111119 = c2322d.f7495w;
                                        if (z10) {
                                            cVar = InterfaceC2854a.c.SAVED;
                                        } else {
                                            cVar = InterfaceC2854a.c.IDLE;
                                        }
                                        atomicReference1111111111119.set(cVar);
                                    }
                                    Unit unit1111111111118 = Unit.f64582a;
                                    r11 = r12;
                                    break;
                                }
                                return enumC18475a;
                            }
                            C2322d.m3658O(c2322d, arrayList);
                            if (c2322d.m3673T()) {
                                c2322d.f7485m.get().setSocialProfileID(str);
                                break;
                            }
                            arrayList.size();
                            mediaLibraryM15114d0 = C10503a.m15114d0();
                            if (mediaLibraryM15114d0 != null) {
                                throw new IllegalStateException((c2322d.f7479g + " : save: MediaLibrary is null").toString());
                            }
                            C3753g c3753gM15136r1111111111115 = ((C10503a) mediaLibraryM15114d0).m15136r0(c2322d.f7485m, arrayList);
                            this.f7515a = r12;
                            this.f7516b = arrayList;
                            this.f7517c = 6;
                            obj = C15515P0.m19376a(c3753gM15136r1111111111115, this);
                            if (obj != enumC18475a) {
                                r10 = r12;
                                arrayList2 = arrayList;
                                c10516c7 = (C10516c) obj;
                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                r12 = c10516c7;
                                String str11111111111111119 = c2322d.f7479g;
                                Thread.currentThread().getName();
                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                    sVMediaError = r12.f38411a;
                                    if (sVMediaError != null) {
                                        enumC10513aCode = sVMediaError.code();
                                    } else {
                                        enumC10513aCode = null;
                                    }
                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                        z10 = false;
                                    }
                                    AtomicReference<InterfaceC2854a.c> atomicReference11111111111110 = c2322d.f7495w;
                                    if (z10) {
                                        cVar = InterfaceC2854a.c.SAVED;
                                    } else {
                                        cVar = InterfaceC2854a.c.IDLE;
                                    }
                                    atomicReference11111111111110.set(cVar);
                                }
                                Unit unit1111111111119 = Unit.f64582a;
                                r11 = r12;
                                break;
                            }
                            return enumC18475a;
                            String str211112 = c2322d.f7479g;
                            SVMediaError sVMediaError1115 = r11.f38411a;
                            Objects.toString(sVMediaError1115 != null ? sVMediaError1115.code() : null);
                            return r11;
                        case 6:
                            arrayList2 = this.f7516b;
                            r10 = this.f7515a;
                            try {
                                C8541r.m11034b(obj);
                                r10 = r10;
                                c10516c7 = (C10516c) obj;
                                C4060K.m6151c(Log.d(c2322d.f7479g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                r12 = c10516c7;
                            } catch (Exception e14) {
                                e = e14;
                                c2322d.f7495w.set(InterfaceC2854a.c.IDLE);
                                e.toString();
                                C2322d.m3660U("exception while saving playlist " + e);
                                c10516c = r10;
                                r12 = c10516c;
                                String str111111111111111110 = c2322d.f7479g;
                                Thread.currentThread().getName();
                                if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                    sVMediaError = r12.f38411a;
                                    if (sVMediaError != null) {
                                        enumC10513aCode = sVMediaError.code();
                                    } else {
                                        enumC10513aCode = null;
                                    }
                                    if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                        z10 = false;
                                    }
                                    AtomicReference<InterfaceC2854a.c> atomicReference11111111111111 = c2322d.f7495w;
                                    if (z10) {
                                        cVar = InterfaceC2854a.c.SAVED;
                                    } else {
                                        cVar = InterfaceC2854a.c.IDLE;
                                    }
                                    atomicReference11111111111111.set(cVar);
                                }
                                Unit unit11111111111110 = Unit.f64582a;
                                r11 = r12;
                                String str211113 = c2322d.f7479g;
                                SVMediaError sVMediaError1116 = r11.f38411a;
                                Objects.toString(sVMediaError1116 != null ? sVMediaError1116.code() : null);
                                return r11;
                            }
                            String str111111111111111111 = c2322d.f7479g;
                            Thread.currentThread().getName();
                            if (c2322d.f7495w.get() == InterfaceC2854a.c.SAVING) {
                                sVMediaError = r12.f38411a;
                                if (sVMediaError != null) {
                                    enumC10513aCode = sVMediaError.code();
                                } else {
                                    enumC10513aCode = null;
                                }
                                if (enumC10513aCode != SVMediaError.EnumC10513a.NoError) {
                                    z10 = false;
                                }
                                AtomicReference<InterfaceC2854a.c> atomicReference11111111111112 = c2322d.f7495w;
                                if (z10) {
                                    cVar = InterfaceC2854a.c.SAVED;
                                } else {
                                    cVar = InterfaceC2854a.c.IDLE;
                                }
                                atomicReference11111111111112.set(cVar);
                            }
                            Unit unit11111111111111 = Unit.f64582a;
                            r11 = r12;
                            String str211114 = c2322d.f7479g;
                            SVMediaError sVMediaError1117 = r11.f38411a;
                            Objects.toString(sVMediaError1117 != null ? sVMediaError1117.code() : null);
                            return r11;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Exception e15) {
                    e = e15;
                }
            } catch (Exception e16) {
                e = e16;
                C4060K.m6151c(Log.e(c2322d.f7479g, "exception in with context while saving playlist " + e));
                r11 = r12;
            }
        }
    }

    /* JADX INFO: renamed from: I9.d$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {404}, m24906m = "invokeSuspend")
    public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f7519a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ i f7520b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(i iVar, Continuation continuation) {
            super(2, continuation);
            this.f7520b = iVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f7520b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f7519a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Boolean bool = Boolean.TRUE;
                this.f7519a = 1;
                if (this.f7520b.invoke(bool, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: I9.d$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$2", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {C13449BR.stationSubTitle}, m24906m = "invokeSuspend")
    public static final class h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C2322d f7521a;

        /* JADX INFO: renamed from: b */
        public int f7522b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaApiResponse f7524d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ i f7525e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(MediaApiResponse mediaApiResponse, i iVar, Continuation continuation) {
            super(2, continuation);
            this.f7524d = mediaApiResponse;
            this.f7525e = iVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2322d.this.new h(this.f7524d, this.f7525e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C2322d c2322d;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f7522b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C2322d c2322d2 = C2322d.this;
                C6877d c6877d = c2322d2.f7487o;
                this.f7521a = c2322d2;
                this.f7522b = 1;
                Object objLoadAll = this.f7524d.loadAll(c6877d, this.f7525e, this);
                if (objLoadAll == enumC18475a) {
                    return enumC18475a;
                }
                obj = objLoadAll;
                c2322d = c2322d2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2322d = this.f7521a;
                C8541r.m11034b(obj);
            }
            c2322d.f7493u = (InterfaceC4124r0) obj;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: I9.d$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$callback$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {1741}, m24906m = "invokeSuspend")
    public static final class i extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C3251h f7526a;

        /* JADX INFO: renamed from: b */
        public List f7527b;

        /* JADX INFO: renamed from: c */
        public int f7528c;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ MediaApiResponse f7530e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ MediaEntity f7531f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean f7532g;

        /* JADX INFO: renamed from: I9.d$i$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$callback$1$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2322d f7533a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ArrayList<MediaEntity> f7534b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2322d c2322d, ArrayList<MediaEntity> arrayList, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f7533a = c2322d;
                this.f7534b = arrayList;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f7533a, this.f7534b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                C2322d.m3656M(this.f7533a, this.f7534b);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: I9.d$i$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements OnDuplicatesDialogEvent.InterfaceC10506a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2322d f7535a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C4111l f7536b;

            public b(C2322d c2322d, C4111l c4111l) {
                this.f7535a = c2322d;
                this.f7536b = c4111l;
            }

            @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.InterfaceC10506a
            /* JADX INFO: renamed from: a */
            public final void mo3650a(boolean z10) {
                String str = this.f7535a.f7479g;
                Thread.currentThread().getName();
                this.f7536b.resumeWith(Boolean.valueOf(z10));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(MediaApiResponse mediaApiResponse, MediaEntity mediaEntity, boolean z10, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f7530e = mediaApiResponse;
            this.f7531f = mediaEntity;
            this.f7532g = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2322d.this.new i(this.f7530e, this.f7531f, this.f7532g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return ((i) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C3251h c3251h;
            List<String> list;
            MediaEntity mediaEntity;
            Map<String, Relationship> relationships;
            Relationship relationship;
            MediaEntity[] entities;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f7528c;
            MediaEntity mediaEntity2 = this.f7531f;
            boolean z10 = this.f7532g;
            C2322d c2322d = C2322d.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String str = c2322d.f7479g;
                Thread.currentThread().getName();
                MediaApiResponse mediaApiResponse = this.f7530e;
                MediaEntity[] data = mediaApiResponse.getData();
                if (data != null && (mediaEntity = data[0]) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get("tracks")) != null && (entities = relationship.getEntities()) != null) {
                    new Integer(entities.length);
                }
                C3249f c3249f = C3249f.f10838a;
                C1074f c1074f = c2322d.f7478f;
                boolean z11 = c2322d.f7476d;
                c3249f.getClass();
                C3251h c3251hM5101b = C3249f.m5101b(mediaApiResponse, c1074f, z11);
                ArrayList arrayListM5102a = c3251hM5101b.m5102a();
                ArrayList<MediaEntity> arrayList = c3251hM5101b.f10848e;
                arrayList.size();
                if (!arrayList.isEmpty()) {
                    c2322d.f7491s = C4101g.m6221c(c2322d.f7487o, c2322d.f7483k, null, new a(c2322d, arrayList, null), 2);
                }
                Pair pairM3672S = c2322d.m3672S(arrayListM5102a);
                List<String> list2 = (List) pairM3672S.getSecond();
                int size = ((List) pairM3672S.getFirst()).size();
                if (size > 0) {
                    if (c2322d.mo3666D(mediaEntity2)) {
                        Objects.toString(mediaEntity2);
                    }
                    Thread.currentThread().getName();
                    this.f7526a = c3251hM5101b;
                    this.f7527b = list2;
                    this.f7528c = 1;
                    C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
                    c4111l.m6245s();
                    c2322d.f7477e.postValue(new OnDuplicatesDialogEvent(list2.size(), size, new b(c2322d, c4111l)));
                    Object objM6244r = c4111l.m6244r();
                    if (objM6244r == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM6244r;
                    c3251h = c3251hM5101b;
                    list = list2;
                } else {
                    Thread.currentThread().getName();
                    c2322d.f7481i.m5108d(c3251hM5101b, null);
                    c2322d.m3675Y(z10);
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = this.f7527b;
            c3251h = this.f7526a;
            C8541r.m11034b(obj);
            if (((Boolean) obj).booleanValue()) {
                c2322d.f7481i.m5108d(c3251h, null);
            } else {
                c2322d.f7481i.m5108d(c3251h, list);
            }
            String str2 = c2322d.f7479g;
            c2322d.mo3666D(mediaEntity2);
            c2322d.m3675Y(z10);
            return Unit.f64582a;
        }
    }

    public C2322d() {
        throw null;
    }

    public C2322d(InterfaceC2854a.b sessionType, InterfaceC4052G scope, MediaApiResponse mediaApiResponse, long j10, MediaEntity mediaEntity, ArrayList arrayList, MediaLibrary mediaLibrary, int i10) throws Exception {
        MediaEntity[] data;
        mediaApiResponse = (i10 & 4) != 0 ? null : mediaApiResponse;
        j10 = (i10 & 8) != 0 ? 0L : j10;
        mediaEntity = (i10 & 16) != 0 ? null : mediaEntity;
        arrayList = (i10 & 32) != 0 ? new ArrayList() : arrayList;
        C19981l.m26525g(sessionType, "sessionType");
        C19981l.m26525g(scope, "scope");
        this.f7473a = scope;
        this.f7474b = j10;
        MutableLiveData<C10512f> mutableLiveData = new MutableLiveData<>();
        this.f7477e = mutableLiveData;
        C1074f c1074f = new C1074f(mutableLiveData);
        this.f7478f = c1074f;
        this.f7479g = InterfaceC2854a.class.getSimpleName();
        this.f7481i = new C3253j(c1074f);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C19981l.m26524f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f7482j = new C4108j0(executorServiceNewSingleThreadExecutor);
        C7858c c7858c = C4087Y.f13770a;
        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
        this.f7483k = executorC7857b;
        ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
        C19981l.m26524f(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(...)");
        this.f7484l = new C4108j0(executorServiceNewSingleThreadExecutor2);
        this.f7486n = new AtomicBoolean(false);
        C6877d c6877dM6142a = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(C1725p.m2943c(), executorC7857b).plus(new C2342x(this)));
        this.f7487o = c6877dM6142a;
        C4677c c4677cM6971a = C4685k.m6971a(com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF, 6, null);
        C4101g.m6221c(scope, null, null, new C2333o(c4677cM6971a, null), 3);
        this.f7488p = c4677cM6971a;
        this.f7495w = new AtomicReference<>(InterfaceC2854a.c.IDLE);
        this.f7472B = 60;
        InterfaceC2854a.a aVar = InterfaceC2854a.a.START;
        System.currentTimeMillis();
        if (mediaLibrary == null) {
            throw new IllegalStateException("MediaApiPlaylistSessionImpl: MediaLibrary is null");
        }
        int i11 = a.f7499a[sessionType.ordinal()];
        if (i11 == 1) {
            this.f7480h = new C2343y(null, 3);
            this.f7485m = SVPlaylistSessionNative.SVPlaylistCreateSession.create(mediaLibrary.mo15090n(), j10, true);
            if (mediaEntity != null) {
                C4101g.m6221c(c6877dM6142a, null, null, new C2320b(this, mediaEntity, null), 3);
            }
            if (!arrayList.isEmpty()) {
                C4101g.m6221c(c6877dM6142a, null, null, new C2321c(this, arrayList, null), 3);
            }
        } else {
            if (i11 != 2) {
                throw new C8537n();
            }
            this.f7480h = new C2343y(mediaApiResponse, 2);
            MediaEntity mediaEntity2 = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
            if (mediaEntity2 == null || !(mediaEntity2 instanceof Playlist)) {
                throw new Exception("Init existing playlist, mediaApiResponse has no playlist inside the response");
            }
            Playlist playlist = (Playlist) mediaEntity2;
            LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            this.f7475c = playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsSmart() : false;
            LibraryAttributes libraryAttributes2 = playlist.getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
            this.f7476d = playlistLibraryAttributes2 != null ? playlistLibraryAttributes2.getIsCollaborative() : false;
            LibraryAttributes libraryAttributes3 = playlist.getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes3 = libraryAttributes3 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes3 : null;
            boolean zIsSharedPlaylist = playlistLibraryAttributes3 != null ? playlistLibraryAttributes3.getIsSharedPlaylist() : false;
            SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRefCreate = SVPlaylistSessionNative.SVPlaylistEditSession.create(mediaLibrary.mo15090n(), j10);
            this.f7485m = sVPlaylistSessionSRefCreate;
            sVPlaylistSessionSRefCreate.get().init();
            makePlaylistVisible(zIsSharedPlaylist);
        }
        this.f7496x = new C1612g();
        System.currentTimeMillis();
        this.f7480h.m3708g();
    }

    /* JADX INFO: renamed from: H */
    public static final void m3651H(C2322d c2322d, C1606a c1606a, String str) {
        c2322d.getClass();
        try {
            C10360c c10360cM3670P = c2322d.m3670P(str, c1606a);
            c10360cM3670P.toString();
            C2343y c2343y = c2322d.f7480h;
            C1610e c1610e = c1606a.f5185c;
            if (c1610e == null) {
                c2343y.m3710i(c10360cM3670P);
                return;
            }
            Map<String, MediaEntity> map = c1610e.f5191b;
            C21136h<C3250g> c21136h = c1610e.f5190a;
            c21136h.f68768b.size();
            map.size();
            c2343y.m3704b(c21136h, c10360cM3670P);
            c2322d.f7491s = C4101g.m6221c(c2322d.f7487o, c2322d.f7483k, null, new C2323e(c2322d, map, null), 2);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            e11.toString();
            EnumC3240a enumC3240a = EnumC3240a.ANTHEM_QUERY;
            String message = e11.getMessage();
            if (message == null) {
                message = "";
            }
            C1074f.m1792b(c2322d.f7478f, message, enumC3240a, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: I */
    public static final Object m3652I(C2322d c2322d, AbstractC18775c abstractC18775c) {
        C2324f c2324f;
        c2322d.getClass();
        if (abstractC18775c instanceof C2324f) {
            c2324f = (C2324f) abstractC18775c;
            int i10 = c2324f.f7542d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2324f.f7542d = i10 - Integer.MIN_VALUE;
            } else {
                c2324f = new C2324f(c2322d, abstractC18775c);
            }
        } else {
            c2324f = new C2324f(c2322d, abstractC18775c);
        }
        Object obj = c2324f.f7540b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c2324f.f7542d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            System.currentTimeMillis();
            C4059J0 c4059j0 = c2322d.f7489q;
            if (c4059j0 != null) {
                c2324f.f7539a = c2322d;
                c2324f.f7542d = 1;
                if (c4059j0.mo6130L(c2324f) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2322d = c2324f.f7539a;
            C8541r.m11034b(obj);
        }
        System.currentTimeMillis();
        String str = c2322d.f7479g;
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX INFO: renamed from: J */
    public static final Object m3653J(C2322d c2322d, EnumC3244a enumC3244a, String str, String str2, String str3, String str4, AbstractC18775c abstractC18775c) {
        C2325g c2325g;
        Object obj;
        Object objPrevious;
        C2322d c2322d2 = c2322d;
        c2322d2.getClass();
        if (abstractC18775c instanceof C2325g) {
            c2325g = (C2325g) abstractC18775c;
            int i10 = c2325g.f7546d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2325g.f7546d = i10 - Integer.MIN_VALUE;
            } else {
                c2325g = new C2325g(c2322d2, abstractC18775c);
            }
        } else {
            c2325g = new C2325g(c2322d2, abstractC18775c);
        }
        C2325g c2325g2 = c2325g;
        Object objM6184c = c2325g2.f7544b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c2325g2.f7546d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6184c);
                C2343y c2343y = c2322d2.f7480h;
                List<C3250g> listMo27837b = c2343y.f7627a.f10845b.mo27837b();
                List<C21136h<C3250g>> revisions = c2343y.f7627a.f10845b.mo27836a(null);
                C1612g c1612g = c2322d2.f7496x;
                c1612g.getClass();
                C19981l.m26525g(revisions, "revisions");
                Iterator it = C10080s.m14402F(revisions).iterator();
                do {
                    ListIterator<T> listIterator = ((C10058J.a) it).f36779a;
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!c1612g.f5197b.containsKey(((C21136h) objPrevious).f68767a));
                C21136h c21136h = (C21136h) objPrevious;
                List<C21136h<C3250g>> listMo27836a = c2343y.f7627a.f10845b.mo27836a(c21136h != null ? c21136h.f68767a : null);
                listMo27837b.size();
                listMo27836a.size();
                long jM2907u = C1710a.m2907u(c2322d2.f7472B, EnumC2037c.SECONDS);
                obj = null;
                try {
                    C2326h c2326h = new C2326h(c2322d2, enumC3244a, str, str2, str3, str4, listMo27837b, c21136h, listMo27836a, null);
                    c2325g2.f7543a = c2322d2;
                    c2325g2.f7546d = 1;
                    objM6184c = C4076S0.m6184c(jM2907u, c2326h, c2325g2);
                    if (objM6184c == enumC18475a) {
                        return enumC18475a;
                    }
                } catch (C4073Q0 unused) {
                    String str5 = c2322d2.f7479g;
                    return obj;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2322d2 = c2325g2.f7543a;
                C8541r.m11034b(objM6184c);
                obj = null;
            }
            return (C1606a) objM6184c;
        } catch (C4073Q0 unused2) {
            obj = null;
        }
    }

    /* JADX INFO: renamed from: K */
    public static final void m3654K(C2322d c2322d, EnumC3244a enumC3244a, C1607b c1607b) {
        EnumC3245b enumC3245b;
        c2322d.getClass();
        Objects.toString(enumC3244a);
        Objects.toString(c1607b);
        switch (a.f7500b[enumC3244a.ordinal()]) {
            case 1:
                enumC3245b = EnumC3245b.INITIALIZE;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                enumC3245b = EnumC3245b.QUERY;
                break;
            default:
                throw new C8537n();
        }
        EnumC3240a enumC3240a = c1607b.f5186a;
        String str = c1607b.f5187b;
        if (str == null) {
            str = "";
        }
        C1074f.m1792b(c2322d.f7478f, str, enumC3240a, 12);
        m3662X(c2322d, enumC3245b, null, null, 14);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: L */
    public static final Object m3655L(C2322d c2322d, MediaEntity mediaEntity, AbstractC18775c abstractC18775c) {
        C2329k c2329k;
        C19960B c19960b;
        c2322d.getClass();
        if (abstractC18775c instanceof C2329k) {
            c2329k = (C2329k) abstractC18775c;
            int i10 = c2329k.f7568e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2329k.f7568e = i10 - Integer.MIN_VALUE;
            } else {
                c2329k = new C2329k(c2322d, abstractC18775c);
            }
        } else {
            c2329k = new C2329k(c2322d, abstractC18775c);
        }
        Object obj = c2329k.f7566c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c2329k.f7568e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c19960b = new C19960B();
            InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(new MediaApiQueryCmd.Builder().forEntity(mediaEntity).withSources(C10060L.m14334q(new Integer(2))).withQueryResults(true).build());
            C2330l c2330l = new C2330l(c19960b, 0);
            c2329k.f7564a = c2322d;
            c2329k.f7565b = c19960b;
            c2329k.f7568e = 1;
            if (interfaceC4864gQueryEntityWithFlow.collect(c2330l, c2329k) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C19960B c19960b2 = c2329k.f7565b;
            C2322d c2322d2 = c2329k.f7564a;
            C8541r.m11034b(obj);
            c19960b = c19960b2;
            c2322d = c2322d2;
        }
        String str = c2322d.f7479g;
        return Boolean.valueOf(c19960b.f64583a);
    }

    /* JADX INFO: renamed from: M */
    public static final void m3656M(C2322d c2322d, List list) {
        Long persistentId;
        if (!c2322d.m3673T()) {
            m3661V("Import - importItems");
            return;
        }
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEntity mediaEntity = (MediaEntity) it.next();
            if (mediaEntity.getPersistentId() == null || ((persistentId = mediaEntity.getPersistentId()) != null && persistentId.longValue() == 0)) {
                LookupItem.LookupItemPtr lookupItemPtrM15057a = C10492a.m15057a(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null));
                if (lookupItemPtrM15057a != null) {
                    arrayList.add(lookupItemPtrM15057a);
                }
            }
        }
        C4059J0 c4059j0 = c2322d.f7491s;
        if (c4059j0 == null || !c4059j0.mo6133e0()) {
            arrayList.size();
            if (arrayList.isEmpty()) {
                return;
            }
            LookupItem.LookupItemPtr[] lookupItemPtrArr = (LookupItem.LookupItemPtr[]) arrayList.toArray(new LookupItem.LookupItemPtr[0]);
            LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector((LookupItem.LookupItemPtr[]) Arrays.copyOf(lookupItemPtrArr, lookupItemPtrArr.length));
            SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = c2322d.f7485m;
            if (sVPlaylistSessionSRef.isNull() || sVPlaylistSessionSRef.get() == null) {
                return;
            }
            C4059J0 c4059j1 = c2322d.f7491s;
            if (c4059j1 == null || !c4059j1.mo6133e0()) {
                StringIntUnorderedMap.StringIntUnorderedMapPtr stringIntUnorderedMapPtrImportItems = sVPlaylistSessionSRef.get().importItems(lookupItemPtrVector);
                if (stringIntUnorderedMapPtrImportItems.get() == null) {
                    return;
                }
                long size = stringIntUnorderedMapPtrImportItems.get().size();
                stringIntUnorderedMapPtrImportItems.get().size();
                if (size > 0) {
                    HashMap map = new HashMap();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        MediaEntity mediaEntity2 = (MediaEntity) it2.next();
                        try {
                            long jM15172at = stringIntUnorderedMapPtrImportItems.get().m15172at(mediaEntity2.getId());
                            if (mediaEntity2.getId() != null) {
                                Long lValueOf = Long.valueOf(jM15172at);
                                String id2 = mediaEntity2.getId();
                                C19981l.m26522d(id2);
                                map.put(id2, lValueOf);
                            } else {
                                C1074f.m1792b(c2322d.f7478f, "Import - importItems oid canot be null", null, 14);
                            }
                        } catch (Exception e10) {
                            m3660U("Import - Exception while trying to get the persistentId of the item imported " + mediaEntity2.getId() + " " + e10);
                        }
                    }
                    C2343y c2343y = c2322d.f7480h;
                    c2343y.f7627a.f10847d.putAll(map);
                    map.size();
                    c2343y.f7627a.f10847d.size();
                }
                System.currentTimeMillis();
                Thread.currentThread().getName();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: N */
    public static final Object m3657N(C2322d c2322d, AbstractC18775c abstractC18775c) {
        C2335q c2335q;
        C20307b c20307bM1394e;
        C2322d c2322d2;
        C20307b c20307b;
        UserProfile userProfile;
        c2322d.getClass();
        if (abstractC18775c instanceof C2335q) {
            c2335q = (C2335q) abstractC18775c;
            int i10 = c2335q.f7594e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2335q.f7594e = i10 - Integer.MIN_VALUE;
            } else {
                c2335q = new C2335q(c2322d, abstractC18775c);
            }
        } else {
            c2335q = new C2335q(c2322d, abstractC18775c);
        }
        Object obj = c2335q.f7592c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c2335q.f7594e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                AppleMusicApplication.C10541a.m15193a();
                UserProfile userProfileM10235c = C7754c.m10235c();
                String socialProfileId = userProfileM10235c != null ? userProfileM10235c.getSocialProfileId() : null;
                if (socialProfileId != null && !C1708A.m2860Q(socialProfileId)) {
                    return socialProfileId;
                }
                c20307bM1394e = C0767v.m1394e();
                if (!c20307bM1394e.m26791a().isLoggedIn()) {
                    return null;
                }
                try {
                    long jDsid = c20307bM1394e.m26791a().dsid();
                    c2335q.f7590a = c2322d;
                    c2335q.f7591b = c20307bM1394e;
                    c2335q.f7594e = 1;
                    Object objM32202a = C25789q.m32202a(jDsid, c2335q);
                    if (objM32202a == enumC18475a) {
                        return enumC18475a;
                    }
                    c2322d2 = c2322d;
                    c20307b = c20307bM1394e;
                    obj = objM32202a;
                } catch (Exception e10) {
                    e = e10;
                    String str = c2322d.f7479g;
                    e.toString();
                    c20307b = c20307bM1394e;
                    userProfile = null;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c20307b = c2335q.f7591b;
                c2322d2 = c2335q.f7590a;
                try {
                    C8541r.m11034b(obj);
                } catch (Exception e11) {
                    c20307bM1394e = c20307b;
                    c2322d = c2322d2;
                    e = e11;
                    String str2 = c2322d.f7479g;
                    e.toString();
                    c20307b = c20307bM1394e;
                    userProfile = null;
                }
            }
            userProfile = (UserProfile) obj;
            if (userProfile == null) {
                return null;
            }
            c20307b.m26797i().addProfile(userProfile);
            String socialProfileId2 = userProfile.getSocialProfileId();
            if (C1708A.m2860Q(socialProfileId2)) {
                return null;
            }
            return socialProfileId2;
        } catch (CancellationException e12) {
            throw e12;
        }
    }

    /* JADX INFO: renamed from: O */
    public static final void m3658O(C2322d c2322d, ArrayList arrayList) {
        if (c2322d.m3673T()) {
            C2343y c2343y = c2322d.f7480h;
            ArrayList arrayList2 = c2343y.f7628b;
            Set setM14433R0 = C10083v.m14433R0(arrayList2);
            ArrayList arrayListM3705c = c2343y.m3705c();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayListM3705c) {
                if (!setM14433R0.contains(Long.valueOf(((Number) obj).longValue()))) {
                    arrayList3.add(obj);
                }
            }
            boolean zIsEmpty = arrayList2.isEmpty();
            SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = c2322d.f7485m;
            if (zIsEmpty) {
                if (arrayList3.isEmpty()) {
                    return;
                }
                sVPlaylistSessionSRef.get().setChangedPids(new Int64Vector.Int64VectorNative(C10085x.f36819a), new Int64Vector.Int64VectorNative(arrayList3));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (!arrayList.contains(Long.valueOf(((Number) obj2).longValue()))) {
                    arrayList4.add(obj2);
                }
            }
            arrayList4.size();
            arrayList3.size();
            if (arrayList4.isEmpty() && arrayList3.isEmpty()) {
                return;
            }
            sVPlaylistSessionSRef.get().setChangedPids(new Int64Vector.Int64VectorNative(arrayList4), new Int64Vector.Int64VectorNative(arrayList3));
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m3659Q(C2322d c2322d) throws Exception {
        if (c2322d.f7475c) {
            throw new Exception("Import - SmartPlaylist cannot be edited");
        }
    }

    /* JADX INFO: renamed from: U */
    public static void m3660U(String str) {
        if (str == null || FirebaseCrashlytics.getInstance() == null) {
            return;
        }
        FirebaseCrashlytics.getInstance().log(str);
    }

    /* JADX INFO: renamed from: V */
    public static void m3661V(String str) {
        m3660U("playlist session ref is invalid release " + str);
    }

    /* JADX INFO: renamed from: X */
    public static void m3662X(C2322d c2322d, EnumC3245b enumC3245b, List list, String str, int i10) {
        int i11 = i10 & 2;
        C10085x c10085x = C10085x.f36819a;
        List list2 = i11 != 0 ? c10085x : list;
        String str2 = (i10 & 8) != 0 ? null : str;
        C2343y c2343y = c2322d.f7480h;
        String strM3706e = c2343y.m3706e("playlist_name_key");
        if (strM3706e == null) {
            strM3706e = "";
        }
        c2322d.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_NAME, strM3706e);
        String strM3706e2 = c2343y.m3706e("playlist_rationale_key");
        String str3 = strM3706e2 == null ? "" : strM3706e2;
        C3241b c3241bM3671R = c2322d.m3671R();
        list2.size();
        Thread.currentThread().getName();
        Objects.toString(enumC3245b);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c2322d.f7473a, C6890q.f23247a, null, new C2341w(c2322d, enumC3245b, list2, c10085x, str3, str2, c3241bM3671R, null), 2);
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: A */
    public final void mo3663A(MediaApiResponse mediaApiResponse) throws Exception {
        C19981l.m26525g(mediaApiResponse, "mediaApiResponse");
        m3674W(mediaApiResponse, false);
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: B */
    public final boolean mo3664B() {
        return this.f7480h.f7627a.f10845b.mo27838c();
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: C */
    public final boolean mo3665C() {
        return this.f7476d;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: D */
    public final boolean mo3666D(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        String id2 = mediaEntity.getId();
        String universalCloudLibraryId = (id2 == null || id2.length() == 0) ? mediaEntity.getUniversalCloudLibraryId() : mediaEntity.getId();
        if (universalCloudLibraryId == null) {
            C1074f.m1792b(this.f7478f, "Id cannot be null in isContainerSelected", null, 14);
            return false;
        }
        C3253j c3253j = this.f7481i;
        c3253j.getClass();
        return c3253j.f10856d.containsKey(universalCloudLibraryId);
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: E */
    public final void mo3667E(MediaEntity mediaEntity, MediaEntity mediaEntity2, int i10) throws Exception {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        m3659Q(this);
        C4101g.m6221c(this.f7487o, this.f7482j, null, new C2340v(this, mediaEntity, mediaEntity2, false, i10, null), 2);
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: F */
    public final void mo3668F(String title) {
        C19981l.m26525g(title, "title");
        InterfaceC2836f.a aVar = InterfaceC2836f.a.PLAYLIST_NAME;
        if (title.equals(getPlaylistProperty(aVar))) {
            return;
        }
        try {
            C2343y c2343y = this.f7480h;
            C10360c c10360c = new C10360c();
            c10360c.put("playlist_name_key", title);
            c2343y.m3710i(c10360c.m14842b());
            setPlaylistProperty(aVar, title);
        } catch (Exception e10) {
            e10.toString();
            EnumC3240a enumC3240a = EnumC3240a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            C1074f.m1792b(this.f7478f, message, enumC3240a, 12);
        }
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: G */
    public final void mo3669G() {
        C4130u0.m6261e(this.f7483k, null);
        C4130u0.m6261e(this.f7482j, null);
        this.f7481i.m5105a();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX INFO: renamed from: P */
    public final C10360c m3670P(String str, C1606a c1606a) {
        String str2;
        C10360c c10360c = new C10360c();
        if (str.length() > 0) {
            c10360c.put("playlist_name_key", str);
        }
        String str3 = (String) C10083v.m14457m0(this.f7496x.f5198c);
        String strM25053d = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str3.length() > 0) {
            c10360c.put("playlist_rationale_key", str3);
        }
        C3241b c3241bM3671R = m3671R();
        C1611f c1611f = c1606a.f5184b;
        if (c3241bM3671R != null) {
            if (c3241bM3671R != null) {
                str2 = c3241bM3671R.f10814a;
            } else {
                str2 = null;
            }
            if (!C19981l.m26521c(str2, c1611f != null ? c1611f.f5192a : null)) {
                if (c1611f != null) {
                    AbstractC18808c.a aVar = AbstractC18808c.f60459d;
                    aVar.getClass();
                    strM25053d = aVar.m25053d(C1611f.Companion.serializer(), c1611f);
                }
                c10360c.put("playlist_safety_key", strM25053d);
            }
        } else {
            String str4 = c1611f != null ? c1611f.f5192a : null;
            if (str4 == null || str4.length() == 0) {
                if (c3241bM3671R != null) {
                    str2 = c3241bM3671R.f10814a;
                } else {
                    str2 = null;
                }
                if (!C19981l.m26521c(str2, c1611f != null ? c1611f.f5192a : null)) {
                    if (c1611f != null) {
                        AbstractC18808c.a aVar2 = AbstractC18808c.f60459d;
                        aVar2.getClass();
                        strM25053d = aVar2.m25053d(C1611f.Companion.serializer(), c1611f);
                    }
                    c10360c.put("playlist_safety_key", strM25053d);
                }
            } else {
                if (c1611f != null) {
                    AbstractC18808c.a aVar3 = AbstractC18808c.f60459d;
                    aVar3.getClass();
                    strM25053d = aVar3.m25053d(C1611f.Companion.serializer(), c1611f);
                }
                c10360c.put("playlist_safety_key", strM25053d);
            }
        }
        return c10360c.m14842b();
    }

    /* JADX INFO: renamed from: R */
    public final C3241b m3671R() {
        String strM3706e = this.f7480h.m3706e("playlist_safety_key");
        if (strM3706e == null) {
            return null;
        }
        try {
            if (strM3706e.length() == 0) {
                return null;
            }
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            aVar.getClass();
            C1611f c1611f = (C1611f) aVar.m25051b(C1611f.Companion.serializer(), strM3706e);
            return new C3241b(c1611f.f5192a, c1611f.f5193b, c1611f.f5194c);
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX INFO: renamed from: S */
    public final Pair m3672S(ArrayList arrayList) {
        boolean z10;
        boolean z11;
        String string;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String id2 = (String) it.next();
            C2343y c2343y = this.f7480h;
            c2343y.getClass();
            C19981l.m26525g(id2, "id");
            List<C3250g> listMo27837b = c2343y.f7627a.f10845b.mo27837b();
            if (!(listMo27837b instanceof Collection) || !listMo27837b.isEmpty()) {
                Iterator<T> it2 = listMo27837b.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z11 = false;
                        break;
                    }
                    C3250g c3250g = (C3250g) it2.next();
                    if (id2.equals(c3250g.f10841c)) {
                        z10 = true;
                    } else {
                        Long l = c3250g.f10842d;
                        if ((l == null || (string = l.toString()) == null) ? false : id2.equals(string)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    if (z10) {
                        z11 = true;
                        break;
                    }
                }
            } else {
                z11 = false;
                break;
            }
            if (!z11) {
                C3253j c3253j = this.f7481i;
                c3253j.getClass();
                C3253j.a aVar = c3253j.f10855c.get(id2);
                if (!((aVar != null ? aVar.f10860d : 0) > 0)) {
                    arrayList2.add(id2);
                }
            }
            arrayList3.add(id2);
        }
        return new Pair(arrayList3, arrayList2);
    }

    /* JADX INFO: renamed from: T */
    public final boolean m3673T() {
        SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = this.f7485m;
        return (sVPlaylistSessionSRef.isNull() || sVPlaylistSessionSRef.get() == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX INFO: renamed from: W */
    public final void m3674W(MediaApiResponse mediaApiResponse, boolean z10) throws Exception {
        String universalCloudLibraryId;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        MediaEntity[] data = mediaApiResponse.getData();
        if (data == null || data.length == 0) {
            return;
        }
        MediaEntity[] data2 = mediaApiResponse.getData();
        MediaEntity mediaEntity = data2 != null ? data2[0] : null;
        String id2 = mediaEntity != null ? mediaEntity.getId() : null;
        if (id2 == null || id2.length() == 0) {
            if (mediaEntity != null) {
                universalCloudLibraryId = mediaEntity.getUniversalCloudLibraryId();
            } else {
                universalCloudLibraryId = null;
            }
        } else if (mediaEntity != null) {
            universalCloudLibraryId = mediaEntity.getId();
        } else {
            universalCloudLibraryId = null;
        }
        Thread.currentThread().getName();
        if (mediaEntity != null) {
            mediaEntity.getPersistentId();
        }
        if (mediaEntity != null && (libraryAttributes2 = mediaEntity.getLibraryAttributes()) != null) {
            libraryAttributes2.getUniversalCloudId();
        }
        if (mediaEntity != null) {
            mediaEntity.getId();
        }
        if (mediaEntity != null) {
            mediaEntity.getId();
        }
        if (mediaEntity != null && (libraryAttributes = mediaEntity.getLibraryAttributes()) != null) {
            libraryAttributes.getCloudId();
        }
        Objects.toString(mediaEntity);
        if (mediaEntity == null || universalCloudLibraryId == null || C1708A.m2860Q(universalCloudLibraryId)) {
            C1074f.m1792b(this.f7478f, "selectContainer container is null", null, 14);
            return;
        }
        if (this.f7475c && !z10) {
            throw new Exception("Import - SmartPlaylist cannot be edited");
        }
        if (mo3666D(mediaEntity)) {
            mediaEntity.toString();
            m3676Z();
            return;
        }
        i iVar = new i(mediaApiResponse, mediaEntity, z10, null);
        boolean z11 = mediaEntity instanceof LibraryPlaylist;
        C6877d c6877d = this.f7487o;
        if (z11) {
            this.f7477e.postValue(new C10511e(C10512f.a.START_PROCESSING_ITEMS));
            AbstractC10525l svQueryResults = mediaApiResponse.getSvQueryResults();
            if (svQueryResults != null) {
                svQueryResults.m15163i();
            }
            this.f7492t = C4101g.m6221c(c6877d, null, null, new g(iVar, null), 3);
            return;
        }
        boolean z12 = mediaEntity instanceof Playlist;
        if (z12 || (mediaEntity instanceof LibraryAlbum) || (mediaEntity instanceof Album)) {
            if (z12) {
                this.f7477e.postValue(new C10511e(C10512f.a.START_PROCESSING_ITEMS));
            }
            this.f7492t = C4101g.m6221c(c6877d, null, null, new h(mediaApiResponse, iVar, null), 3);
        } else {
            C1074f.m1792b(this.f7478f, "Not supported container " + mediaEntity, null, 14);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m3675Y(boolean z10) {
        if (!z10) {
            m3676Z();
            return;
        }
        mo3677a();
        C10510d c10510d = new C10510d(C10512f.a.PROCESSING_COMPLETE);
        this.f7480h.m3708g();
        this.f7477e.postValue(c10510d);
    }

    /* JADX INFO: renamed from: Z */
    public final void m3676Z() {
        int iM5103a = this.f7481i.m5106b().m5103a();
        C2343y c2343y = this.f7480h;
        c2343y.m3708g();
        c2343y.m3708g();
        this.f7477e.postValue(new C10509c(c2343y.m3708g() + iM5103a));
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: a */
    public final void mo3677a() {
        C3253j c3253j = this.f7481i;
        try {
            this.f7480h.m3703a(c3253j);
            C10510d c10510d = new C10510d(C10512f.a.PROCESSING_COMPLETE);
            this.f7480h.m3708g();
            this.f7477e.postValue(c10510d);
        } catch (Exception e10) {
            e10.toString();
            C1074f c1074f = this.f7478f;
            EnumC3240a enumC3240a = EnumC3240a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            C1074f.m1792b(c1074f, message, enumC3240a, 12);
        } finally {
            c3253j.m5105a();
        }
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: b */
    public final Unit mo3678b() {
        C4101g.m6221c(this.f7487o, null, null, new C2328j(this, null), 3);
        return Unit.f64582a;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: c */
    public final Unit mo3679c() {
        this.f7489q = C4101g.m6221c(this.f7487o, null, null, new C2331m(this, null), 3);
        return Unit.f64582a;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: d */
    public final String mo3680d() {
        return this.f7496x.f5199d.f5259b.get();
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: f */
    public final boolean mo3681f(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        C3253j c3253j = this.f7481i;
        c3253j.getClass();
        C3253j.a aVar = c3253j.f10855c.get(mediaEntity.getId());
        return (aVar != null ? aVar.f10860d : 0) > 0;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: g */
    public final void mo3682g(MediaApiResponse mediaApiResponse) {
        C19981l.m26525g(mediaApiResponse, "mediaApiResponse");
        this.f7492t = C4101g.m6219a(this.f7487o, null, null, new c(mediaApiResponse, null), 3);
    }

    @Override // p201J9.InterfaceC2854a
    public final String getPlaylistProperty(InterfaceC2836f.a propertyType) {
        C19981l.m26525g(propertyType, "propertyType");
        propertyType.toString();
        if (!m3673T()) {
            m3661V("getPlaylistProperty");
            return "";
        }
        Data.DataPtr playlistProperty = this.f7485m.get().getPlaylistProperty(propertyType.m4690a());
        if ((playlistProperty != null ? playlistProperty.get() : null) == null || playlistProperty.get().getLength() <= 0) {
            return "";
        }
        String string = playlistProperty.get().toString();
        playlistProperty.deallocate();
        return string;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: h */
    public final String mo3683h() {
        return this.f7496x.f5199d.f5260c.get();
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: i */
    public final Long mo3684i() {
        Attributes attributes;
        Long durationInMillis;
        C2343y c2343y = this.f7480h;
        int iM3708g = c2343y.m3708g();
        long jLongValue = 0;
        for (int i10 = 0; i10 < iM3708g; i10++) {
            C3250g c3250gMo27839d = c2343y.f7627a.f10845b.mo27839d(i10);
            MediaEntity mediaEntity = c3250gMo27839d != null ? c3250gMo27839d.f10843e : null;
            jLongValue += (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (durationInMillis = attributes.getDurationInMillis()) == null) ? 0L : durationInMillis.longValue();
        }
        return new Long(jLongValue / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
    }

    @Override // p201J9.InterfaceC2854a
    public final boolean isPlaylistVisible() {
        if (m3673T()) {
            return this.f7485m.get().isPlaylistVisible();
        }
        m3661V("isPlaylistVisible");
        return false;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: j */
    public final Unit mo3685j(String str, EnumC3244a enumC3244a) {
        Thread.currentThread();
        Looper.getMainLooper().getThread();
        Thread.currentThread().getName();
        this.f7488p.mo6950e(C4101g.m6221c(this.f7487o, null, EnumC4056I.LAZY, new C2332n(this, enumC3244a, str, null), 1));
        return Unit.f64582a;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: k */
    public final MediaEntity mo3686k(int i10) {
        C3250g c3250gMo27839d;
        if (!m3673T() || (c3250gMo27839d = this.f7480h.f7627a.f10845b.mo27839d(i10)) == null) {
            return null;
        }
        return c3250gMo27839d.f10843e;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: l */
    public final Object mo3687l(MediaEntity mediaEntity, PlaylistEditViewModel.C11100l c11100l) throws Exception {
        m3659Q(this);
        Object objM6278O = C4101g.m6219a(this.f7487o, this.f7482j, null, new C2339u(this, mediaEntity, null), 2).m6278O(c11100l);
        return objM6278O == EnumC18475a.COROUTINE_SUSPENDED ? objM6278O : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: m */
    public final Object mo3688m(ArrayList arrayList, MediaEntity mediaEntity, boolean z10, final int i10, int i11, boolean z11, AbstractC18775c abstractC18775c) {
        C2336r c2336r;
        long j10;
        int size;
        final C19960B c19960b;
        MediaEntity mediaEntity2;
        boolean z12;
        int i12;
        boolean z13;
        List<MediaEntity> list;
        Integer endPointType;
        Long persistentId;
        Integer endPointType2;
        String universalCloudLibraryId;
        String id2;
        final C2322d c2322d = this;
        C1074f c1074f = c2322d.f7478f;
        if (abstractC18775c instanceof C2336r) {
            c2336r = (C2336r) abstractC18775c;
            int i13 = c2336r.f7605l;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c2336r.f7605l = i13 - Integer.MIN_VALUE;
            } else {
                c2336r = new C2336r(c2322d, abstractC18775c);
            }
        } else {
            c2336r = new C2336r(c2322d, abstractC18775c);
        }
        C2336r c2336r2 = c2336r;
        Object obj = c2336r2.f7603j;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i14 = c2336r2.f7605l;
        boolean z14 = true;
        if (i14 == 0) {
            C8541r.m11034b(obj);
            arrayList.size();
            Thread.currentThread().getName();
            arrayList.size();
            Iterator it = arrayList.iterator();
            HashMap map = new HashMap();
            ArrayList arrayList2 = new ArrayList();
            while (it.hasNext()) {
                Object next = it.next();
                C19981l.m26524f(next, "next(...)");
                MediaEntity mediaEntity3 = (MediaEntity) next;
                LibraryAttributes libraryAttributes = mediaEntity3.getLibraryAttributes();
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                boolean z15 = ((itemLibraryAttributes == null || (endPointType2 = itemLibraryAttributes.getEndPointType()) == null || endPointType2.intValue() != 2) && (itemLibraryAttributes == null || (endPointType = itemLibraryAttributes.getEndPointType()) == null || endPointType.intValue() != 1)) ? false : true;
                if (c2322d.f7476d && itemLibraryAttributes != null && itemLibraryAttributes.getAssetAdamId() == 0 && z15 && arrayList.size() == 1) {
                    C1074f.m1792b(c1074f, "trying to add uploaded item to collaborative playlist.", null, 14);
                    return Unit.f64582a;
                }
                String strValueOf = z15 ? String.valueOf(mediaEntity3.getPersistentId()) : mediaEntity3.getId();
                if (strValueOf != null) {
                    mediaEntity3.getPersistentId();
                    arrayList2.add(strValueOf);
                    if ((!z15 && mediaEntity3.getPersistentId() == null) || ((persistentId = mediaEntity3.getPersistentId()) != null && persistentId.longValue() == 0)) {
                        map.put(strValueOf, mediaEntity3);
                    }
                } else {
                    it.remove();
                }
            }
            j10 = 0;
            if (arrayList.isEmpty()) {
                C1074f.m1792b(c1074f, "mediaEntities list is empty", null, 14);
                return Unit.f64582a;
            }
            arrayList.size();
            new ArrayList().addAll(map.keySet());
            c2322d.f7491s = C4101g.m6221c(c2322d.f7487o, c2322d.f7483k, null, new C2337s(c2322d, map, arrayList, null), 2);
            final Pair pairM3672S = c2322d.m3672S(arrayList2);
            size = ((List) pairM3672S.getFirst()).size();
            c19960b = new C19960B();
            c19960b.f64583a = true;
            if (size > 0) {
                final Semaphore semaphore = new Semaphore(0);
                OnDuplicatesDialogEvent onDuplicatesDialogEvent = new OnDuplicatesDialogEvent(((List) pairM3672S.getSecond()).size(), arrayList.size(), new OnDuplicatesDialogEvent.InterfaceC10506a() { // from class: I9.a
                    @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.InterfaceC10506a
                    /* JADX INFO: renamed from: a */
                    public final void mo3650a(boolean z16) {
                        C2322d c2322d2 = this.f7462a;
                        String str = c2322d2.f7479g;
                        Thread.currentThread().getName();
                        c19960b.f64583a = z16;
                        if (!z16) {
                            Thread.currentThread().getName();
                            c2322d2.f7477e.postValue(new C10507a((String) ((List) pairM3672S.getFirst()).get(0), i10));
                        }
                        semaphore.release();
                    }
                });
                Thread.currentThread().getName();
                c2322d.f7477e.postValue(onDuplicatesDialogEvent);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                C2338t c2338t = new C2338t(semaphore, null);
                c2336r2.f7595a = c2322d;
                c2336r2.f7596b = arrayList;
                mediaEntity2 = mediaEntity;
                c2336r2.f7597c = mediaEntity2;
                c2336r2.f7598d = c19960b;
                z12 = z10;
                c2336r2.f7599e = z12;
                i12 = i11;
                c2336r2.f7601g = i12;
                z13 = z11;
                c2336r2.f7600f = z13;
                c2336r2.f7602h = size;
                c2336r2.f7605l = 1;
                if (C4101g.m6224f(executorC7857b, c2338t, c2336r2) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                mediaEntity2 = mediaEntity;
                z12 = z10;
                i12 = i11;
                z13 = z11;
                C4060K.m6151c(Log.d(c2322d.f7479g, C0001b.m5e("Select entity", Thread.currentThread().getName())));
            }
            list = arrayList;
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i15 = c2336r2.f7602h;
            boolean z16 = c2336r2.f7600f;
            int i16 = c2336r2.f7601g;
            boolean z17 = c2336r2.f7599e;
            C19960B c19960b2 = c2336r2.f7598d;
            MediaEntity mediaEntity4 = c2336r2.f7597c;
            list = c2336r2.f7596b;
            C2322d c2322d2 = c2336r2.f7595a;
            C8541r.m11034b(obj);
            size = i15;
            z13 = z16;
            i12 = i16;
            c19960b = c19960b2;
            c2322d = c2322d2;
            j10 = 0;
            z12 = z17;
            mediaEntity2 = mediaEntity4;
        }
        if (size != 0 && !c19960b.f64583a) {
            z14 = false;
        }
        String str = c2322d.f7479g;
        if (z14) {
            String id3 = mediaEntity2 != null ? mediaEntity2.getId() : null;
            if (id3 == null || id3.length() == 0) {
                if (mediaEntity2 != null) {
                    universalCloudLibraryId = mediaEntity2.getUniversalCloudLibraryId();
                } else {
                    universalCloudLibraryId = null;
                }
            } else if (mediaEntity2 != null) {
                universalCloudLibraryId = mediaEntity2.getId();
            } else {
                universalCloudLibraryId = null;
            }
            for (MediaEntity mediaEntity5 : list) {
                if (mediaEntity5.getId() != null) {
                    if (universalCloudLibraryId == null) {
                        id2 = mediaEntity5.getId();
                        C19981l.m26522d(id2);
                    } else {
                        id2 = universalCloudLibraryId;
                    }
                    C3253j c3253j = c2322d.f7481i;
                    c3253j.getClass();
                    String id4 = mediaEntity5.getId();
                    if (id4 != null) {
                        Long persistentId2 = mediaEntity5.getPersistentId();
                        int i17 = i12;
                        c3253j.m5107c(id4, id2, persistentId2 != null ? persistentId2.longValue() : j10, mediaEntity5, i17);
                        i12 = i17;
                    } else {
                        C1074f c1074f2 = c3253j.f10853a;
                        if (c1074f2 != null) {
                            C1074f.m1792b(c1074f2, "Id cannot be null when inserting to selection", null, 14);
                        }
                    }
                } else {
                    C1074f.m1792b(c2322d.f7478f, "Id cannot be null in addEntities", null, 14);
                }
            }
            if (z13) {
                c2322d.m3675Y(z12);
            }
        }
        return Unit.f64582a;
    }

    @Override // p201J9.InterfaceC2854a
    public final void makePlaylistVisible(boolean z10) {
        if (!m3673T()) {
            m3661V("makePlaylistVisible");
            return;
        }
        try {
            this.f7485m.get().makePlaylistVisible(z10);
        } catch (Exception e10) {
            m3661V("makePlaylistVisible I believe faulting not implemented message: " + e10.getMessage());
        }
    }

    @Override // p201J9.InterfaceC2854a
    public final void moveItemToIdx(int i10, int i11) {
        try {
            m3659Q(this);
            this.f7480h.m3707f(i10, i11);
            m3662X(this, EnumC3245b.MOVE, null, null, 14);
        } catch (Exception e10) {
            e10.toString();
            EnumC3240a enumC3240a = EnumC3240a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            C1074f.m1792b(this.f7478f, message, enumC3240a, 12);
        }
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: n */
    public final void mo3689n(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        C4101g.m6221c(this.f7487o, this.f7482j, null, new d(mediaEntity, mediaEntity2, null), 2);
    }

    @Override // p201J9.InterfaceC2854a
    public final int numOfItems() {
        return this.f7480h.m3708g();
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: o */
    public final boolean mo3690o(String str) {
        if (str != null) {
            C3253j c3253j = this.f7481i;
            c3253j.getClass();
            C3253j.a aVar = c3253j.f10855c.get(str);
            if ((aVar != null ? aVar.f10860d : 0) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: p */
    public final boolean mo3691p() {
        return this.f7480h.f7627a.f10845b.mo27842g();
    }

    @Override // p201J9.InterfaceC2854a
    public final long playlistPersistentID() {
        return m3673T() ? this.f7485m.get().persistentID() : this.f7474b;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: q */
    public final void mo3692q(List<Integer> list) throws Exception {
        list.size();
        m3659Q(this);
        try {
            this.f7480h.m3709h(list);
        } catch (Exception e10) {
            e10.toString();
            EnumC3240a enumC3240a = EnumC3240a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            C1074f.m1792b(this.f7478f, message, enumC3240a, 12);
        }
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: r */
    public final Unit mo3693r(PlaylistEditViewModel.C11101m c11101m) {
        C2343y c2343y = this.f7480h;
        try {
            if (c2343y.f7627a.f10845b.mo27842g()) {
                c2343y.f7627a.f10845b.mo27843h();
                C2343y.m3702d(c2343y.f7627a.f10845b);
            }
            c2343y.m3708g();
            m3675Y(true);
            m3662X(this, EnumC3245b.REDO, null, null, 14);
        } catch (Exception e10) {
            C4130u0.m6265i(c11101m.getContext());
            e10.toString();
            EnumC3240a enumC3240a = EnumC3240a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            C1074f.m1792b(this.f7478f, message, enumC3240a, 12);
        }
        return Unit.f64582a;
    }

    @Override // p201J9.InterfaceC2854a
    public final void release() {
        Objects.toString(this.f7495w);
        if (this.f7486n.compareAndSet(false, true)) {
            C4101g.m6221c(this.f7473a, this.f7484l, null, new b(null), 2).mo6129G(new C0595k(this, 2));
        }
    }

    @Override // p201J9.InterfaceC2854a
    public final void removeItemAtIdx(int i10) throws Exception {
        m3659Q(this);
        mo3692q(C10076o.m14386p(Integer.valueOf(i10)));
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: s */
    public final String mo3694s() {
        return getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_NAME);
    }

    @Override // p201J9.InterfaceC2854a
    public final MutableLiveData sessionLiveData() {
        return this.f7477e;
    }

    @Override // p201J9.InterfaceC2854a
    public final SVMediaError setPlaylistProperty(InterfaceC2836f.a propertyType, String str) {
        C19981l.m26525g(propertyType, "propertyType");
        propertyType.toString();
        SVMediaError sVMediaError = new SVMediaError(SVMediaError.EnumC10513a.NoError);
        if (str != null) {
            SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = this.f7485m;
            if (!sVPlaylistSessionSRef.isNull()) {
                if (!m3673T()) {
                    m3661V("setPlaylistProperty");
                    return sVMediaError;
                }
                byte[] bytes = str.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                Data.DataPtr dataPtrCreate = Data.DataPtr.create(bytes, bytes.length, true);
                MediaErr.MediaError playlistProperty = sVPlaylistSessionSRef.get().setPlaylistProperty(propertyType.m4690a(), dataPtrCreate);
                dataPtrCreate.deallocate();
                return new SVMediaError(playlistProperty.errorCode());
            }
        }
        m3661V("setPlaylistProperty maybe session null");
        return sVMediaError;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: t */
    public final void mo3695t(InterfaceC2854a.a moveState) {
        C19981l.m26525g(moveState, "moveState");
        moveState.toString();
        if (moveState == InterfaceC2854a.a.END) {
            InterfaceC2854a.a aVar = InterfaceC2854a.a.START;
        }
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: u */
    public final Unit mo3696u(PlaylistEditViewModel.C11107s c11107s) {
        C2343y c2343y = this.f7480h;
        try {
            if (c2343y.f7627a.f10845b.mo27838c()) {
                c2343y.f7627a.f10845b.mo27844i();
                C2343y.m3702d(c2343y.f7627a.f10845b);
            }
            c2343y.m3708g();
            m3675Y(true);
            m3662X(this, EnumC3245b.UNDO, null, null, 14);
        } catch (Exception e10) {
            C4130u0.m6265i(c11107s.getContext());
            e10.toString();
            EnumC3240a enumC3240a = EnumC3240a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            C1074f.m1792b(this.f7478f, message, enumC3240a, 12);
        }
        return Unit.f64582a;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: v */
    public final CoverArtworkRecipe mo3697v() {
        return CoverArtworkRecipe.INSTANCE.createCoverArtworkRecipe(getPlaylistProperty(InterfaceC2836f.a.PLAYLIST_COVER_ARTWORK_RECIPE));
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: w */
    public final void mo3698w(CoverArtworkRecipe recipe) {
        C19981l.m26525g(recipe, "recipe");
        setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_COVER_ARTWORK_RECIPE, recipe.pack());
        recipe.toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: x */
    public final Object mo3699x(Continuation<? super C10516c> continuation) throws Throwable {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f7514c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f7514c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objM6278O = eVar.f7512a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = eVar.f7514c;
        if (i11 == 0) {
            C8541r.m11034b(objM6278O);
            C4068O c4068oM6219a = C4101g.m6219a(this.f7473a, this.f7484l, null, new f(null), 2);
            this.f7494v = c4068oM6219a;
            eVar.f7514c = 1;
            objM6278O = c4068oM6219a.m6278O(eVar);
            if (objM6278O == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM6278O);
        }
        C10516c c10516c = (C10516c) objM6278O;
        return c10516c == null ? new C10516c(new SVMediaError(SVMediaError.EnumC10513a.SavingPlaylistBusy)) : c10516c;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: y */
    public final InterfaceC2854a.c mo3700y() {
        InterfaceC2854a.c cVar = this.f7495w.get();
        C19981l.m26524f(cVar, "get(...)");
        return cVar;
    }

    @Override // p201J9.InterfaceC2854a
    /* JADX INFO: renamed from: z */
    public final C3252i mo3701z() {
        return this.f7481i.m5106b();
    }
}
