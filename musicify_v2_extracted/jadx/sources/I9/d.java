package I9;

import Gj.A;
import Gj.C1149a;
import Gj.C1150b;
import Nj.AbstractC1687a;
import Nj.C1699g;
import Nj.C1706j0;
import Nj.C1709l;
import Nj.C1727u0;
import Nj.G;
import Nj.H;
import Nj.I;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.K;
import Nj.O;
import Nj.Q0;
import Nj.S0;
import Nj.Y;
import Qj.InterfaceC1832g;
import Uj.C2505d;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.W;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.P0;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import gk.AbstractC5005c;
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
import kotlin.jvm.internal.B;
import p042bi.J;
import p042bi.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements J9.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f7394A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f7395B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f7396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<com.apple.android.medialibrary.playlist.events.f> f7400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ee.f f7401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f7402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f7403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K9.j f7404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1706j0 f7405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Xj.b f7406k;
    public final C1706j0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SVPlaylistSessionNative.SVPlaylistSessionSRef f7407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f7408n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C2505d f7409o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Pj.c f7410p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public J0 f7411q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public J0 f7412r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public J0 f7413s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public AbstractC1687a f7414t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public InterfaceC1721r0 f7415u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public O f7416v;
    public final AtomicReference<J9.a.c> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final G9.g f7417x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7418y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f7419z;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f7421b;

        static {
            int[] iArr = new int[J9.a.b.values().length];
            try {
                iArr[J9.a.b.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[J9.a.b.EXISTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7420a = iArr;
            int[] iArr2 = new int[K9.a.values().length];
            try {
                iArr2[K9.a.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[K9.a.QUERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[K9.a.ADD.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[K9.a.REFRESH.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[K9.a.REORDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[K9.a.TITLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            f7421b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$release$1", f = "MediaApiPlaylistSessionImpl.kt", l = {774, 797}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7422a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0076, code lost:
        
            if (r7.L(r6) == r0) goto L37;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f7422a
                r2 = 0
                r3 = 2
                r4 = 1
                I9.d r5 = I9.d.this
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                p020ai.r.b(r7)
                goto L79
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                p020ai.r.b(r7)
                goto L39
            L1f:
                p020ai.r.b(r7)
                Nj.O r7 = r5.f7416v
                if (r7 == 0) goto L39
                boolean r7 = r7.isActive()
                if (r7 != r4) goto L39
                Nj.O r7 = r5.f7416v
                if (r7 == 0) goto L39
                r6.f7422a = r4
                java.lang.Object r7 = r7.L(r6)
                if (r7 != r0) goto L39
                goto L78
            L39:
                java.lang.String r7 = r5.f7402g
                J6.q.f9219o = r4
                boolean r7 = r5.T()
                if (r7 == 0) goto L88
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r7 = r5.f7407m
                boolean r7 = r7.isNull()
                if (r7 != 0) goto L8d
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r7 = r5.f7407m
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r7 = r7.get()
                r7.cancel()
                Nj.J0 r7 = r5.f7413s
                if (r7 == 0) goto L5b
                r7.isActive()
            L5b:
                Nj.J0 r7 = r5.f7413s
                if (r7 == 0) goto L7b
                boolean r7 = r7.isActive()
                if (r7 != r4) goto L7b
                Nj.J0 r7 = r5.f7413s
                if (r7 == 0) goto L6c
                r7.a(r2)
            L6c:
                Nj.J0 r7 = r5.f7413s
                if (r7 == 0) goto L79
                r6.f7422a = r3
                java.lang.Object r6 = r7.L(r6)
                if (r6 != r0) goto L79
            L78:
                return r0
            L79:
                java.lang.String r6 = r5.f7402g
            L7b:
                java.lang.String r6 = r5.f7402g
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r6 = r5.f7407m
                r6.deallocate()
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r6 = r5.f7407m
                r6.setNull()
                goto L8d
            L88:
                java.lang.String r6 = "release"
                I9.d.V(r6)
            L8d:
                K9.j r6 = r5.f7404i
                r6.a()
                I9.y r6 = r5.f7403h
                r6.getClass()
                K9.h r7 = new K9.h
                r0 = 63
                r7.<init>(r2, r2, r2, r0)
                r6.f7547a = r7
                Nj.J0 r6 = r5.f7413s
                if (r6 == 0) goto La7
                r6.a(r2)
            La7:
                G9.g r6 = r5.f7417x
                java.util.LinkedHashMap r7 = r6.f5159b
                r7.clear()
                java.util.ArrayList r7 = r6.f5160c
                r7.clear()
                G9.s r6 = r6.f5161d
                java.util.concurrent.atomic.AtomicReference<java.lang.String> r7 = r6.f5221b
                r7.set(r2)
                java.util.concurrent.atomic.AtomicReference<java.lang.String> r6 = r6.f5222c
                r6.set(r2)
                Uj.d r6 = r5.f7409o
                Nj.H.d(r6, r2)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: I9.d.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$removeContainer$1", f = "MediaApiPlaylistSessionImpl.kt", l = {BR.subtitleVisibility}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f7424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7425b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaApiResponse f7427d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$removeContainer$1$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d f7428a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MediaApiResponse f7429b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar, MediaApiResponse mediaApiResponse, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f7428a = dVar;
                this.f7429b = mediaApiResponse;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f7428a, this.f7429b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((a) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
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
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                String universalCloudLibraryId;
                Map<String, Relationship> relationships;
                MediaEntity[] entities;
                Integer numValueOf;
                Integer numValueOf2;
                int length;
                String id2;
                Relationship relationship;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                d dVar = this.f7428a;
                K9.j jVar = dVar.f7404i;
                jVar.getClass();
                MediaApiResponse mediaApiResponse = this.f7429b;
                kotlin.jvm.internal.l.g(mediaApiResponse, "mediaApiResponse");
                com.apple.android.medialibrary.results.l svQueryResults = mediaApiResponse.getSvQueryResults();
                long[] jArrB = svQueryResults != null ? svQueryResults.b() : null;
                long[] jArrI = svQueryResults != null ? svQueryResults.i() : null;
                MediaEntity[] data = mediaApiResponse.getData();
                Ee.f fVar = jVar.f10731a;
                if (data != null && data.length != 0) {
                    MediaEntity[] data2 = mediaApiResponse.getData();
                    kotlin.jvm.internal.l.d(data2);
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
                    if (universalCloudLibraryId != null && !A.Q(universalCloudLibraryId)) {
                        boolean z10 = mediaEntity instanceof Playlist;
                        if (z10) {
                            if (kotlin.jvm.internal.l.c(jArrB != null ? Integer.valueOf(jArrB.length) : null, jArrI != null ? Integer.valueOf(jArrI.length) : null)) {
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
                                        if (jArrB != null) {
                                            numValueOf2 = Integer.valueOf(jArrB.length);
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        if (kotlin.jvm.internal.l.c(numValueOf, numValueOf2)) {
                                            if (entities != null) {
                                                length = entities.length;
                                                while (i10 < length) {
                                                    id2 = entities[i10].getId();
                                                    if (!TextUtils.isEmpty(id2)) {
                                                        if (fVar != null) {
                                                            Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                        }
                                                    } else if (fVar != null) {
                                                        Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                    i10++;
                                                }
                                            }
                                        } else if (entities != null) {
                                            length = entities.length;
                                            while (i10 < length) {
                                                id2 = entities[i10].getId();
                                                if (!TextUtils.isEmpty(id2)) {
                                                    if (fVar != null) {
                                                        Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                } else if (fVar != null) {
                                                    Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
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
                                        if (jArrB != null) {
                                            numValueOf2 = Integer.valueOf(jArrB.length);
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        if (kotlin.jvm.internal.l.c(numValueOf, numValueOf2)) {
                                            if (entities != null) {
                                                length = entities.length;
                                                while (i10 < length) {
                                                    id2 = entities[i10].getId();
                                                    if (!TextUtils.isEmpty(id2)) {
                                                        if (fVar != null) {
                                                            Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                        }
                                                    } else if (fVar != null) {
                                                        Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                    i10++;
                                                }
                                            }
                                        } else if (entities != null) {
                                            length = entities.length;
                                            while (i10 < length) {
                                                id2 = entities[i10].getId();
                                                if (!TextUtils.isEmpty(id2)) {
                                                    if (fVar != null) {
                                                        Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                } else if (fVar != null) {
                                                    Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                }
                                                i10++;
                                            }
                                        }
                                    }
                                    jVar.f10734d.remove(universalCloudLibraryId);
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
                                        if (jArrB != null) {
                                            numValueOf2 = Integer.valueOf(jArrB.length);
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        if (kotlin.jvm.internal.l.c(numValueOf, numValueOf2)) {
                                            if (entities != null) {
                                                length = entities.length;
                                                while (i10 < length) {
                                                    id2 = entities[i10].getId();
                                                    if (!TextUtils.isEmpty(id2)) {
                                                        if (fVar != null) {
                                                            Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                        }
                                                    } else if (fVar != null) {
                                                        Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                    i10++;
                                                }
                                            }
                                        } else if (entities != null) {
                                            length = entities.length;
                                            while (i10 < length) {
                                                id2 = entities[i10].getId();
                                                if (!TextUtils.isEmpty(id2)) {
                                                    if (fVar != null) {
                                                        Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                } else if (fVar != null) {
                                                    Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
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
                                        if (jArrB != null) {
                                            numValueOf2 = Integer.valueOf(jArrB.length);
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        if (kotlin.jvm.internal.l.c(numValueOf, numValueOf2)) {
                                            if (entities != null) {
                                                length = entities.length;
                                                while (i10 < length) {
                                                    id2 = entities[i10].getId();
                                                    if (!TextUtils.isEmpty(id2)) {
                                                        if (fVar != null) {
                                                            Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                        }
                                                    } else if (fVar != null) {
                                                        Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                    i10++;
                                                }
                                            }
                                        } else if (entities != null) {
                                            length = entities.length;
                                            while (i10 < length) {
                                                id2 = entities[i10].getId();
                                                if (!TextUtils.isEmpty(id2)) {
                                                    if (fVar != null) {
                                                        Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                    }
                                                } else if (fVar != null) {
                                                    Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                                }
                                                i10++;
                                            }
                                        }
                                    }
                                    jVar.f10734d.remove(universalCloudLibraryId);
                                }
                            } else if (fVar != null) {
                                Ee.f.b(fVar, "Ids and Pids are not the same size", null, 14);
                            }
                        } else if ((mediaEntity instanceof LibraryPlaylist) || jArrI != null) {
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
                                if (jArrB != null) {
                                    numValueOf2 = Integer.valueOf(jArrB.length);
                                } else {
                                    numValueOf2 = null;
                                }
                                if (kotlin.jvm.internal.l.c(numValueOf, numValueOf2) || (mediaEntity instanceof Playlist)) {
                                    if (entities != null) {
                                        length = entities.length;
                                        while (i10 < length) {
                                            id2 = entities[i10].getId();
                                            if (!TextUtils.isEmpty(id2) && !kotlin.jvm.internal.l.c(id2, "0")) {
                                                jVar.e(String.valueOf(id2), universalCloudLibraryId);
                                            } else if (fVar != null) {
                                                Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                            }
                                            i10++;
                                        }
                                    }
                                } else if (jArrB != null) {
                                    int length2 = jArrB.length;
                                    while (i10 < length2) {
                                        long j10 = jArrB[i10];
                                        if (!TextUtils.isEmpty(String.valueOf(j10)) && !kotlin.jvm.internal.l.c(String.valueOf(j10), "0")) {
                                            jVar.e(String.valueOf(j10), universalCloudLibraryId);
                                        } else if (fVar != null) {
                                            Ee.f.b(fVar, "Id cannot be 0 or empty in an playlist ", null, 14);
                                        }
                                        i10++;
                                    }
                                }
                            } else if (jArrB == null || jArrB.length != 0) {
                                if (jArrB != null) {
                                    int length3 = jArrB.length;
                                    while (i10 < length3) {
                                        jVar.e(String.valueOf(jArrB[i10]), universalCloudLibraryId);
                                        i10++;
                                    }
                                }
                            } else if (fVar != null) {
                                Ee.f.b(fVar, "ids cannot be 0  zero from query results", null, 14);
                            }
                            jVar.f10734d.remove(universalCloudLibraryId);
                        } else if (fVar != null) {
                            Ee.f.b(fVar, "persistentIds are null", null, 14);
                        }
                    } else if (fVar != null) {
                        Ee.f.b(fVar, "containerId cannot be 0", null, 14);
                    }
                } else if (fVar != null) {
                    Ee.f.b(fVar, "removeContainer mediaresponse is null or empty", null, 14);
                }
                dVar.Z();
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MediaApiResponse mediaApiResponse, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f7427d = mediaApiResponse;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new c(this.f7427d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            d dVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f7425b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                d dVar2 = d.this;
                C2505d c2505d = dVar2.f7409o;
                MediaApiResponse mediaApiResponse = this.f7427d;
                a aVar2 = new a(dVar2, mediaApiResponse, null);
                this.f7424a = dVar2;
                this.f7425b = 1;
                Object objLoadAll = mediaApiResponse.loadAll(c2505d, aVar2, this);
                if (objLoadAll == aVar) {
                    return aVar;
                }
                obj = objLoadAll;
                dVar = dVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = this.f7424a;
                p020ai.r.b(obj);
            }
            dVar.f7415u = (InterfaceC1721r0) obj;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: I9.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$removeItem$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
    public static final class C0067d extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f7431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f7432c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0067d(MediaEntity mediaEntity, MediaEntity mediaEntity2, Continuation<? super C0067d> continuation) {
            super(2, continuation);
            this.f7431b = mediaEntity;
            this.f7432c = mediaEntity2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new C0067d(this.f7431b, this.f7432c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0067d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x003e  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String universalCloudLibraryId;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            List<MediaEntity> listL = Bd.c.l(this.f7431b);
            d dVar = d.this;
            dVar.getClass();
            listL.size();
            Thread.currentThread().getName();
            if (!listL.isEmpty()) {
                MediaEntity mediaEntity = this.f7432c;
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
                for (MediaEntity mediaEntity2 : listL) {
                    if (mediaEntity2.getId() != null) {
                        String id3 = universalCloudLibraryId == null ? mediaEntity2.getId() : universalCloudLibraryId;
                        if (id3 != null) {
                            K9.j jVar = dVar.f7404i;
                            jVar.getClass();
                            String id4 = mediaEntity2.getId();
                            if (id4 != null) {
                                jVar.e(id4, id3);
                            } else {
                                Ee.f fVar = jVar.f10731a;
                                if (fVar != null) {
                                    Ee.f.b(fVar, "Id cannot be null when removing to selection", null, 14);
                                }
                            }
                        }
                    } else {
                        Ee.f.b(dVar.f7401f, "Id cannot be null in removeEntities", null, 14);
                    }
                }
                dVar.Z();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", f = "MediaApiPlaylistSessionImpl.kt", l = {752}, m = "save")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f7433a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7435c;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f7433a = obj;
            this.f7435c |= Integer.MIN_VALUE;
            return d.this.x(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$save$2", f = "MediaApiPlaylistSessionImpl.kt", l = {680, 682, 684, 686, 705, 718}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<G, Continuation<? super com.apple.android.medialibrary.results.c>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.medialibrary.results.c f7436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f7437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7438c;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super com.apple.android.medialibrary.results.c> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ?? r10;
            ?? cVar;
            ?? r11;
            SVMediaError sVMediaError;
            SVMediaError.a aVarCode;
            J9.a.c cVar2;
            com.apple.android.medialibrary.results.c cVar3;
            AbstractC1687a abstractC1687a;
            com.apple.android.medialibrary.results.c cVar4;
            InterfaceC1721r0 interfaceC1721r0;
            com.apple.android.medialibrary.results.c cVar5;
            J0 j10;
            com.apple.android.medialibrary.results.c cVar6;
            String strD;
            String str;
            ArrayList arrayList;
            MediaLibrary mediaLibraryD0;
            ArrayList arrayList2;
            com.apple.android.medialibrary.results.c cVar7;
            com.apple.android.medialibrary.results.c cVar8;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            ?? r12 = this.f7438c;
            boolean z10 = true;
            d dVar = d.this;
            try {
                try {
                    switch (r12) {
                        case 0:
                            p020ai.r.b(obj);
                            com.apple.android.medialibrary.results.c cVar9 = new com.apple.android.medialibrary.results.c(new SVMediaError(SVMediaError.a.InvalidEntity));
                            String str2 = dVar.f7402g;
                            AtomicReference<J9.a.c> atomicReference = dVar.w;
                            dVar.d();
                            Objects.toString(atomicReference);
                            if (dVar.w.get() == J9.a.c.IDLE && !dVar.f7407m.isNull()) {
                                dVar.w.set(J9.a.c.SAVING);
                                J0 j11 = dVar.f7412r;
                                cVar3 = cVar9;
                                if (j11 == null) {
                                    String str3 = dVar.f7402g;
                                    abstractC1687a = dVar.f7414t;
                                    cVar4 = cVar3;
                                    if (abstractC1687a != null) {
                                        String str4 = dVar.f7402g;
                                        interfaceC1721r0 = dVar.f7415u;
                                        cVar5 = cVar4;
                                        if (interfaceC1721r0 != null) {
                                            String str5 = dVar.f7402g;
                                            j10 = dVar.f7413s;
                                            cVar6 = cVar5;
                                            if (j10 != null) {
                                                String str6 = dVar.f7402g;
                                                H.g(dVar.f7396a);
                                                C1727u0.m(dVar.f7406k);
                                                C1727u0.m(dVar.l);
                                                C1727u0.m(dVar.f7405j);
                                                strD = dVar.d();
                                                if (strD != null) {
                                                    dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                }
                                                Thread.currentThread().getName();
                                                if (!dVar.f7399d) {
                                                    str = null;
                                                    r12 = cVar6;
                                                    if (!dVar.f7399d) {
                                                    }
                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                    if (str == null) {
                                                        d.O(dVar, arrayList);
                                                        if (dVar.T()) {
                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR0, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str7 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference2 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference2.set(cVar2);
                                                            }
                                                            Unit unit = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                    } else {
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR1 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR1, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str8 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference3 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference3.set(cVar2);
                                                            }
                                                            Unit unit2 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                    }
                                                    break;
                                                } else {
                                                    this.f7436a = cVar6;
                                                    this.f7438c = 5;
                                                    obj = d.N(dVar, this);
                                                    cVar7 = cVar6;
                                                    if (obj != aVar) {
                                                        str = (String) obj;
                                                        r12 = cVar7;
                                                        if (!dVar.f7399d) {
                                                        }
                                                        arrayList = new ArrayList(dVar.f7403h.c());
                                                        if (str == null) {
                                                            d.O(dVar, arrayList);
                                                            if (dVar.T()) {
                                                                dVar.f7407m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR2 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR2, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str9 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference4 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference4.set(cVar2);
                                                                }
                                                                Unit unit3 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                        } else {
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR3 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR3, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str10 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference5 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference5.set(cVar2);
                                                                }
                                                                Unit unit4 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                        }
                                                        break;
                                                    }
                                                }
                                            } else {
                                                this.f7436a = cVar5;
                                                this.f7438c = 4;
                                                cVar6 = cVar5;
                                                if (j10.L(this) != aVar) {
                                                    String str11 = dVar.f7402g;
                                                    H.g(dVar.f7396a);
                                                    C1727u0.m(dVar.f7406k);
                                                    C1727u0.m(dVar.l);
                                                    C1727u0.m(dVar.f7405j);
                                                    strD = dVar.d();
                                                    if (strD != null) {
                                                        dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                    }
                                                    Thread.currentThread().getName();
                                                    if (!dVar.f7399d) {
                                                        str = null;
                                                        r12 = cVar6;
                                                        if (!dVar.f7399d) {
                                                        }
                                                        arrayList = new ArrayList(dVar.f7403h.c());
                                                        if (str == null) {
                                                            d.O(dVar, arrayList);
                                                            if (dVar.T()) {
                                                                dVar.f7407m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR4 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR4, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str12 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference6 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference6.set(cVar2);
                                                                }
                                                                Unit unit5 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                        } else {
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR5 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR5, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str13 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference7 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference7.set(cVar2);
                                                                }
                                                                Unit unit6 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                        }
                                                        break;
                                                    } else {
                                                        this.f7436a = cVar6;
                                                        this.f7438c = 5;
                                                        obj = d.N(dVar, this);
                                                        cVar7 = cVar6;
                                                        if (obj != aVar) {
                                                            str = (String) obj;
                                                            r12 = cVar7;
                                                            if (!dVar.f7399d) {
                                                            }
                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                            if (str == null) {
                                                                d.O(dVar, arrayList);
                                                                if (dVar.T()) {
                                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR6 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR6, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str14 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference8 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference8.set(cVar2);
                                                                    }
                                                                    Unit unit7 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR7 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR7, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str15 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference9 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference9.set(cVar2);
                                                                    }
                                                                    Unit unit8 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            this.f7436a = cVar4;
                                            this.f7438c = 3;
                                            cVar5 = cVar4;
                                            if (interfaceC1721r0.L(this) != aVar) {
                                                String str16 = dVar.f7402g;
                                                j10 = dVar.f7413s;
                                                cVar6 = cVar5;
                                                if (j10 != null) {
                                                    String str17 = dVar.f7402g;
                                                    H.g(dVar.f7396a);
                                                    C1727u0.m(dVar.f7406k);
                                                    C1727u0.m(dVar.l);
                                                    C1727u0.m(dVar.f7405j);
                                                    strD = dVar.d();
                                                    if (strD != null) {
                                                        dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                    }
                                                    Thread.currentThread().getName();
                                                    if (!dVar.f7399d) {
                                                        str = null;
                                                        r12 = cVar6;
                                                        if (!dVar.f7399d) {
                                                        }
                                                        arrayList = new ArrayList(dVar.f7403h.c());
                                                        if (str == null) {
                                                            d.O(dVar, arrayList);
                                                            if (dVar.T()) {
                                                                dVar.f7407m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR8 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR8, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str18 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference10 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference10.set(cVar2);
                                                                }
                                                                Unit unit9 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                        } else {
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR9 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR9, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str19 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference11 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference11.set(cVar2);
                                                                }
                                                                Unit unit10 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                        }
                                                        break;
                                                    } else {
                                                        this.f7436a = cVar6;
                                                        this.f7438c = 5;
                                                        obj = d.N(dVar, this);
                                                        cVar7 = cVar6;
                                                        if (obj != aVar) {
                                                            str = (String) obj;
                                                            r12 = cVar7;
                                                            if (!dVar.f7399d) {
                                                            }
                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                            if (str == null) {
                                                                d.O(dVar, arrayList);
                                                                if (dVar.T()) {
                                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR10 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR10, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str110 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference12 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference12.set(cVar2);
                                                                    }
                                                                    Unit unit11 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR11 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR11, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str111 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference13 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference13.set(cVar2);
                                                                    }
                                                                    Unit unit12 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    this.f7436a = cVar5;
                                                    this.f7438c = 4;
                                                    cVar6 = cVar5;
                                                    if (j10.L(this) != aVar) {
                                                        String str112 = dVar.f7402g;
                                                        H.g(dVar.f7396a);
                                                        C1727u0.m(dVar.f7406k);
                                                        C1727u0.m(dVar.l);
                                                        C1727u0.m(dVar.f7405j);
                                                        strD = dVar.d();
                                                        if (strD != null) {
                                                            dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!dVar.f7399d) {
                                                            str = null;
                                                            r12 = cVar6;
                                                            if (!dVar.f7399d) {
                                                            }
                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                            if (str == null) {
                                                                d.O(dVar, arrayList);
                                                                if (dVar.T()) {
                                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR12 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR12, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str113 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference14 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference14.set(cVar2);
                                                                    }
                                                                    Unit unit13 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR13 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR13, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str114 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference15 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference15.set(cVar2);
                                                                    }
                                                                    Unit unit14 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7436a = cVar6;
                                                            this.f7438c = 5;
                                                            obj = d.N(dVar, this);
                                                            cVar7 = cVar6;
                                                            if (obj != aVar) {
                                                                str = (String) obj;
                                                                r12 = cVar7;
                                                                if (!dVar.f7399d) {
                                                                }
                                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                                if (str == null) {
                                                                    d.O(dVar, arrayList);
                                                                    if (dVar.T()) {
                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR14 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR14, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str115 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference16 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference16.set(cVar2);
                                                                        }
                                                                        Unit unit15 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR15 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR15, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str116 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference17 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference17.set(cVar2);
                                                                        }
                                                                        Unit unit16 = Unit.f62964a;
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
                                        this.f7436a = cVar3;
                                        this.f7438c = 2;
                                        cVar4 = cVar3;
                                        if (abstractC1687a.L(this) != aVar) {
                                            String str20 = dVar.f7402g;
                                            interfaceC1721r0 = dVar.f7415u;
                                            cVar5 = cVar4;
                                            if (interfaceC1721r0 != null) {
                                                String str117 = dVar.f7402g;
                                                j10 = dVar.f7413s;
                                                cVar6 = cVar5;
                                                if (j10 != null) {
                                                    String str118 = dVar.f7402g;
                                                    H.g(dVar.f7396a);
                                                    C1727u0.m(dVar.f7406k);
                                                    C1727u0.m(dVar.l);
                                                    C1727u0.m(dVar.f7405j);
                                                    strD = dVar.d();
                                                    if (strD != null) {
                                                        dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                    }
                                                    Thread.currentThread().getName();
                                                    if (!dVar.f7399d) {
                                                        str = null;
                                                        r12 = cVar6;
                                                        if (!dVar.f7399d) {
                                                        }
                                                        arrayList = new ArrayList(dVar.f7403h.c());
                                                        if (str == null) {
                                                            d.O(dVar, arrayList);
                                                            if (dVar.T()) {
                                                                dVar.f7407m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR16 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR16, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str119 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference18 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference18.set(cVar2);
                                                                }
                                                                Unit unit17 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                        } else {
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR17 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR17, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str1110 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference19 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference19.set(cVar2);
                                                                }
                                                                Unit unit18 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                        }
                                                        break;
                                                    } else {
                                                        this.f7436a = cVar6;
                                                        this.f7438c = 5;
                                                        obj = d.N(dVar, this);
                                                        cVar7 = cVar6;
                                                        if (obj != aVar) {
                                                            str = (String) obj;
                                                            r12 = cVar7;
                                                            if (!dVar.f7399d) {
                                                            }
                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                            if (str == null) {
                                                                d.O(dVar, arrayList);
                                                                if (dVar.T()) {
                                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR18 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR18, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str1111 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference110 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference110.set(cVar2);
                                                                    }
                                                                    Unit unit19 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR19 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR19, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str1112 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference111 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference111.set(cVar2);
                                                                    }
                                                                    Unit unit110 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    this.f7436a = cVar5;
                                                    this.f7438c = 4;
                                                    cVar6 = cVar5;
                                                    if (j10.L(this) != aVar) {
                                                        String str1113 = dVar.f7402g;
                                                        H.g(dVar.f7396a);
                                                        C1727u0.m(dVar.f7406k);
                                                        C1727u0.m(dVar.l);
                                                        C1727u0.m(dVar.f7405j);
                                                        strD = dVar.d();
                                                        if (strD != null) {
                                                            dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!dVar.f7399d) {
                                                            str = null;
                                                            r12 = cVar6;
                                                            if (!dVar.f7399d) {
                                                            }
                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                            if (str == null) {
                                                                d.O(dVar, arrayList);
                                                                if (dVar.T()) {
                                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR110, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str1114 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference112 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference112.set(cVar2);
                                                                    }
                                                                    Unit unit111 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR111, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str1115 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference113 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference113.set(cVar2);
                                                                    }
                                                                    Unit unit112 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7436a = cVar6;
                                                            this.f7438c = 5;
                                                            obj = d.N(dVar, this);
                                                            cVar7 = cVar6;
                                                            if (obj != aVar) {
                                                                str = (String) obj;
                                                                r12 = cVar7;
                                                                if (!dVar.f7399d) {
                                                                }
                                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                                if (str == null) {
                                                                    d.O(dVar, arrayList);
                                                                    if (dVar.T()) {
                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR112, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str1116 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference114 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference114.set(cVar2);
                                                                        }
                                                                        Unit unit113 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR113, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str1117 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference115 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference115.set(cVar2);
                                                                        }
                                                                        Unit unit114 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.f7436a = cVar4;
                                                this.f7438c = 3;
                                                cVar5 = cVar4;
                                                if (interfaceC1721r0.L(this) != aVar) {
                                                    String str1118 = dVar.f7402g;
                                                    j10 = dVar.f7413s;
                                                    cVar6 = cVar5;
                                                    if (j10 != null) {
                                                        String str1119 = dVar.f7402g;
                                                        H.g(dVar.f7396a);
                                                        C1727u0.m(dVar.f7406k);
                                                        C1727u0.m(dVar.l);
                                                        C1727u0.m(dVar.f7405j);
                                                        strD = dVar.d();
                                                        if (strD != null) {
                                                            dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!dVar.f7399d) {
                                                            str = null;
                                                            r12 = cVar6;
                                                            if (!dVar.f7399d) {
                                                            }
                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                            if (str == null) {
                                                                d.O(dVar, arrayList);
                                                                if (dVar.T()) {
                                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR114, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str11110 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference116 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference116.set(cVar2);
                                                                    }
                                                                    Unit unit115 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR115, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str11111 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference117 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference117.set(cVar2);
                                                                    }
                                                                    Unit unit116 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7436a = cVar6;
                                                            this.f7438c = 5;
                                                            obj = d.N(dVar, this);
                                                            cVar7 = cVar6;
                                                            if (obj != aVar) {
                                                                str = (String) obj;
                                                                r12 = cVar7;
                                                                if (!dVar.f7399d) {
                                                                }
                                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                                if (str == null) {
                                                                    d.O(dVar, arrayList);
                                                                    if (dVar.T()) {
                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR116 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR116, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str11112 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference118 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference118.set(cVar2);
                                                                        }
                                                                        Unit unit117 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR117 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR117, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str11113 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference119 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference119.set(cVar2);
                                                                        }
                                                                        Unit unit118 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        this.f7436a = cVar5;
                                                        this.f7438c = 4;
                                                        cVar6 = cVar5;
                                                        if (j10.L(this) != aVar) {
                                                            String str11114 = dVar.f7402g;
                                                            H.g(dVar.f7396a);
                                                            C1727u0.m(dVar.f7406k);
                                                            C1727u0.m(dVar.l);
                                                            C1727u0.m(dVar.f7405j);
                                                            strD = dVar.d();
                                                            if (strD != null) {
                                                                dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                            }
                                                            Thread.currentThread().getName();
                                                            if (!dVar.f7399d) {
                                                                str = null;
                                                                r12 = cVar6;
                                                                if (!dVar.f7399d) {
                                                                }
                                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                                if (str == null) {
                                                                    d.O(dVar, arrayList);
                                                                    if (dVar.T()) {
                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR118 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR118, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str11115 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference1110 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference1110.set(cVar2);
                                                                        }
                                                                        Unit unit119 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR119 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR119, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str11116 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference1111 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference1111.set(cVar2);
                                                                        }
                                                                        Unit unit1110 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            } else {
                                                                this.f7436a = cVar6;
                                                                this.f7438c = 5;
                                                                obj = d.N(dVar, this);
                                                                cVar7 = cVar6;
                                                                if (obj != aVar) {
                                                                    str = (String) obj;
                                                                    r12 = cVar7;
                                                                    if (!dVar.f7399d) {
                                                                    }
                                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                                    if (str == null) {
                                                                        d.O(dVar, arrayList);
                                                                        if (dVar.T()) {
                                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                                        }
                                                                        arrayList.size();
                                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                        if (mediaLibraryD0 != null) {
                                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        Mh.g gVarR1110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                        this.f7436a = r12;
                                                                        this.f7437b = arrayList;
                                                                        this.f7438c = 6;
                                                                        obj = P0.a(gVarR1110, this);
                                                                        if (obj != aVar) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = cVar8;
                                                                            String str11117 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference1112 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference1112.set(cVar2);
                                                                            }
                                                                            Unit unit1111 = Unit.f62964a;
                                                                            r11 = r12;
                                                                        }
                                                                    } else {
                                                                        arrayList.size();
                                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                        if (mediaLibraryD0 != null) {
                                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        Mh.g gVarR1111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                        this.f7436a = r12;
                                                                        this.f7437b = arrayList;
                                                                        this.f7438c = 6;
                                                                        obj = P0.a(gVarR1111, this);
                                                                        if (obj != aVar) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = cVar8;
                                                                            String str11118 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference1113 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference1113.set(cVar2);
                                                                            }
                                                                            Unit unit1112 = Unit.f62964a;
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
                                    this.f7436a = cVar9;
                                    this.f7438c = 1;
                                    cVar3 = cVar9;
                                    if (j11.L(this) != aVar) {
                                        String str21 = dVar.f7402g;
                                        abstractC1687a = dVar.f7414t;
                                        cVar4 = cVar3;
                                        if (abstractC1687a != null) {
                                            String str22 = dVar.f7402g;
                                            interfaceC1721r0 = dVar.f7415u;
                                            cVar5 = cVar4;
                                            if (interfaceC1721r0 != null) {
                                                String str11119 = dVar.f7402g;
                                                j10 = dVar.f7413s;
                                                cVar6 = cVar5;
                                                if (j10 != null) {
                                                    String str111110 = dVar.f7402g;
                                                    H.g(dVar.f7396a);
                                                    C1727u0.m(dVar.f7406k);
                                                    C1727u0.m(dVar.l);
                                                    C1727u0.m(dVar.f7405j);
                                                    strD = dVar.d();
                                                    if (strD != null) {
                                                        dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                    }
                                                    Thread.currentThread().getName();
                                                    if (!dVar.f7399d) {
                                                        str = null;
                                                        r12 = cVar6;
                                                        if (!dVar.f7399d) {
                                                        }
                                                        arrayList = new ArrayList(dVar.f7403h.c());
                                                        if (str == null) {
                                                            d.O(dVar, arrayList);
                                                            if (dVar.T()) {
                                                                dVar.f7407m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR1112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR1112, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str111111 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference1114 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference1114.set(cVar2);
                                                                }
                                                                Unit unit1113 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                        } else {
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR1113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR1113, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str111112 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference1115 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference1115.set(cVar2);
                                                                }
                                                                Unit unit1114 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                        }
                                                        break;
                                                    } else {
                                                        this.f7436a = cVar6;
                                                        this.f7438c = 5;
                                                        obj = d.N(dVar, this);
                                                        cVar7 = cVar6;
                                                        if (obj != aVar) {
                                                            str = (String) obj;
                                                            r12 = cVar7;
                                                            if (!dVar.f7399d) {
                                                            }
                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                            if (str == null) {
                                                                d.O(dVar, arrayList);
                                                                if (dVar.T()) {
                                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR1114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR1114, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str111113 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference1116 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference1116.set(cVar2);
                                                                    }
                                                                    Unit unit1115 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR1115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR1115, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str111114 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference1117 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference1117.set(cVar2);
                                                                    }
                                                                    Unit unit1116 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    this.f7436a = cVar5;
                                                    this.f7438c = 4;
                                                    cVar6 = cVar5;
                                                    if (j10.L(this) != aVar) {
                                                        String str111115 = dVar.f7402g;
                                                        H.g(dVar.f7396a);
                                                        C1727u0.m(dVar.f7406k);
                                                        C1727u0.m(dVar.l);
                                                        C1727u0.m(dVar.f7405j);
                                                        strD = dVar.d();
                                                        if (strD != null) {
                                                            dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!dVar.f7399d) {
                                                            str = null;
                                                            r12 = cVar6;
                                                            if (!dVar.f7399d) {
                                                            }
                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                            if (str == null) {
                                                                d.O(dVar, arrayList);
                                                                if (dVar.T()) {
                                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR1116 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR1116, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str111116 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference1118 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference1118.set(cVar2);
                                                                    }
                                                                    Unit unit1117 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR1117 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR1117, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str111117 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference1119 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference1119.set(cVar2);
                                                                    }
                                                                    Unit unit1118 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7436a = cVar6;
                                                            this.f7438c = 5;
                                                            obj = d.N(dVar, this);
                                                            cVar7 = cVar6;
                                                            if (obj != aVar) {
                                                                str = (String) obj;
                                                                r12 = cVar7;
                                                                if (!dVar.f7399d) {
                                                                }
                                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                                if (str == null) {
                                                                    d.O(dVar, arrayList);
                                                                    if (dVar.T()) {
                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR1118 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR1118, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str111118 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference11110 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference11110.set(cVar2);
                                                                        }
                                                                        Unit unit1119 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR1119 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR1119, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str111119 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference11111 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference11111.set(cVar2);
                                                                        }
                                                                        Unit unit11110 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.f7436a = cVar4;
                                                this.f7438c = 3;
                                                cVar5 = cVar4;
                                                if (interfaceC1721r0.L(this) != aVar) {
                                                    String str111120 = dVar.f7402g;
                                                    j10 = dVar.f7413s;
                                                    cVar6 = cVar5;
                                                    if (j10 != null) {
                                                        String str1111110 = dVar.f7402g;
                                                        H.g(dVar.f7396a);
                                                        C1727u0.m(dVar.f7406k);
                                                        C1727u0.m(dVar.l);
                                                        C1727u0.m(dVar.f7405j);
                                                        strD = dVar.d();
                                                        if (strD != null) {
                                                            dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!dVar.f7399d) {
                                                            str = null;
                                                            r12 = cVar6;
                                                            if (!dVar.f7399d) {
                                                            }
                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                            if (str == null) {
                                                                d.O(dVar, arrayList);
                                                                if (dVar.T()) {
                                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR11110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR11110, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str1111111 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference11112 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference11112.set(cVar2);
                                                                    }
                                                                    Unit unit11111 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR11111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR11111, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str1111112 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference11113 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference11113.set(cVar2);
                                                                    }
                                                                    Unit unit11112 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7436a = cVar6;
                                                            this.f7438c = 5;
                                                            obj = d.N(dVar, this);
                                                            cVar7 = cVar6;
                                                            if (obj != aVar) {
                                                                str = (String) obj;
                                                                r12 = cVar7;
                                                                if (!dVar.f7399d) {
                                                                }
                                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                                if (str == null) {
                                                                    d.O(dVar, arrayList);
                                                                    if (dVar.T()) {
                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR11112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR11112, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str1111113 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference11114 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference11114.set(cVar2);
                                                                        }
                                                                        Unit unit11113 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR11113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR11113, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str1111114 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference11115 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference11115.set(cVar2);
                                                                        }
                                                                        Unit unit11114 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        this.f7436a = cVar5;
                                                        this.f7438c = 4;
                                                        cVar6 = cVar5;
                                                        if (j10.L(this) != aVar) {
                                                            String str1111115 = dVar.f7402g;
                                                            H.g(dVar.f7396a);
                                                            C1727u0.m(dVar.f7406k);
                                                            C1727u0.m(dVar.l);
                                                            C1727u0.m(dVar.f7405j);
                                                            strD = dVar.d();
                                                            if (strD != null) {
                                                                dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                            }
                                                            Thread.currentThread().getName();
                                                            if (!dVar.f7399d) {
                                                                str = null;
                                                                r12 = cVar6;
                                                                if (!dVar.f7399d) {
                                                                }
                                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                                if (str == null) {
                                                                    d.O(dVar, arrayList);
                                                                    if (dVar.T()) {
                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR11114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR11114, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str1111116 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference11116 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference11116.set(cVar2);
                                                                        }
                                                                        Unit unit11115 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR11115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR11115, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str1111117 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference11117 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference11117.set(cVar2);
                                                                        }
                                                                        Unit unit11116 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            } else {
                                                                this.f7436a = cVar6;
                                                                this.f7438c = 5;
                                                                obj = d.N(dVar, this);
                                                                cVar7 = cVar6;
                                                                if (obj != aVar) {
                                                                    str = (String) obj;
                                                                    r12 = cVar7;
                                                                    if (!dVar.f7399d) {
                                                                    }
                                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                                    if (str == null) {
                                                                        d.O(dVar, arrayList);
                                                                        if (dVar.T()) {
                                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                                        }
                                                                        arrayList.size();
                                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                        if (mediaLibraryD0 != null) {
                                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        Mh.g gVarR11116 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                        this.f7436a = r12;
                                                                        this.f7437b = arrayList;
                                                                        this.f7438c = 6;
                                                                        obj = P0.a(gVarR11116, this);
                                                                        if (obj != aVar) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = cVar8;
                                                                            String str1111118 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference11118 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference11118.set(cVar2);
                                                                            }
                                                                            Unit unit11117 = Unit.f62964a;
                                                                            r11 = r12;
                                                                        }
                                                                    } else {
                                                                        arrayList.size();
                                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                        if (mediaLibraryD0 != null) {
                                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        Mh.g gVarR11117 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                        this.f7436a = r12;
                                                                        this.f7437b = arrayList;
                                                                        this.f7438c = 6;
                                                                        obj = P0.a(gVarR11117, this);
                                                                        if (obj != aVar) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = cVar8;
                                                                            String str1111119 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference11119 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference11119.set(cVar2);
                                                                            }
                                                                            Unit unit11118 = Unit.f62964a;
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
                                            this.f7436a = cVar3;
                                            this.f7438c = 2;
                                            cVar4 = cVar3;
                                            if (abstractC1687a.L(this) != aVar) {
                                                String str23 = dVar.f7402g;
                                                interfaceC1721r0 = dVar.f7415u;
                                                cVar5 = cVar4;
                                                if (interfaceC1721r0 != null) {
                                                    String str111121 = dVar.f7402g;
                                                    j10 = dVar.f7413s;
                                                    cVar6 = cVar5;
                                                    if (j10 != null) {
                                                        String str11111110 = dVar.f7402g;
                                                        H.g(dVar.f7396a);
                                                        C1727u0.m(dVar.f7406k);
                                                        C1727u0.m(dVar.l);
                                                        C1727u0.m(dVar.f7405j);
                                                        strD = dVar.d();
                                                        if (strD != null) {
                                                            dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                        }
                                                        Thread.currentThread().getName();
                                                        if (!dVar.f7399d) {
                                                            str = null;
                                                            r12 = cVar6;
                                                            if (!dVar.f7399d) {
                                                            }
                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                            if (str == null) {
                                                                d.O(dVar, arrayList);
                                                                if (dVar.T()) {
                                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                                }
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR11118 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR11118, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str11111111 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference111110 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference111110.set(cVar2);
                                                                    }
                                                                    Unit unit11119 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            } else {
                                                                arrayList.size();
                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                if (mediaLibraryD0 != null) {
                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                }
                                                                Mh.g gVarR11119 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                this.f7436a = r12;
                                                                this.f7437b = arrayList;
                                                                this.f7438c = 6;
                                                                obj = P0.a(gVarR11119, this);
                                                                if (obj != aVar) {
                                                                    r10 = r12;
                                                                    arrayList2 = arrayList;
                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                    r12 = cVar8;
                                                                    String str11111112 = dVar.f7402g;
                                                                    Thread.currentThread().getName();
                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                        sVMediaError = r12.f37816a;
                                                                        if (sVMediaError != null) {
                                                                            aVarCode = sVMediaError.code();
                                                                        } else {
                                                                            aVarCode = null;
                                                                        }
                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                            z10 = false;
                                                                        }
                                                                        AtomicReference<J9.a.c> atomicReference111111 = dVar.w;
                                                                        if (z10) {
                                                                            cVar2 = J9.a.c.SAVED;
                                                                        } else {
                                                                            cVar2 = J9.a.c.IDLE;
                                                                        }
                                                                        atomicReference111111.set(cVar2);
                                                                    }
                                                                    Unit unit111110 = Unit.f62964a;
                                                                    r11 = r12;
                                                                }
                                                            }
                                                            break;
                                                        } else {
                                                            this.f7436a = cVar6;
                                                            this.f7438c = 5;
                                                            obj = d.N(dVar, this);
                                                            cVar7 = cVar6;
                                                            if (obj != aVar) {
                                                                str = (String) obj;
                                                                r12 = cVar7;
                                                                if (!dVar.f7399d) {
                                                                }
                                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                                if (str == null) {
                                                                    d.O(dVar, arrayList);
                                                                    if (dVar.T()) {
                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR111110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR111110, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str11111113 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference111112 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference111112.set(cVar2);
                                                                        }
                                                                        Unit unit111111 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR111111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR111111, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str11111114 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference111113 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference111113.set(cVar2);
                                                                        }
                                                                        Unit unit111112 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        this.f7436a = cVar5;
                                                        this.f7438c = 4;
                                                        cVar6 = cVar5;
                                                        if (j10.L(this) != aVar) {
                                                            String str11111115 = dVar.f7402g;
                                                            H.g(dVar.f7396a);
                                                            C1727u0.m(dVar.f7406k);
                                                            C1727u0.m(dVar.l);
                                                            C1727u0.m(dVar.f7405j);
                                                            strD = dVar.d();
                                                            if (strD != null) {
                                                                dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                            }
                                                            Thread.currentThread().getName();
                                                            if (!dVar.f7399d) {
                                                                str = null;
                                                                r12 = cVar6;
                                                                if (!dVar.f7399d) {
                                                                }
                                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                                if (str == null) {
                                                                    d.O(dVar, arrayList);
                                                                    if (dVar.T()) {
                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR111112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR111112, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str11111116 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference111114 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference111114.set(cVar2);
                                                                        }
                                                                        Unit unit111113 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR111113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR111113, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str11111117 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference111115 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference111115.set(cVar2);
                                                                        }
                                                                        Unit unit111114 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            } else {
                                                                this.f7436a = cVar6;
                                                                this.f7438c = 5;
                                                                obj = d.N(dVar, this);
                                                                cVar7 = cVar6;
                                                                if (obj != aVar) {
                                                                    str = (String) obj;
                                                                    r12 = cVar7;
                                                                    if (!dVar.f7399d) {
                                                                    }
                                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                                    if (str == null) {
                                                                        d.O(dVar, arrayList);
                                                                        if (dVar.T()) {
                                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                                        }
                                                                        arrayList.size();
                                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                        if (mediaLibraryD0 != null) {
                                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        Mh.g gVarR111114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                        this.f7436a = r12;
                                                                        this.f7437b = arrayList;
                                                                        this.f7438c = 6;
                                                                        obj = P0.a(gVarR111114, this);
                                                                        if (obj != aVar) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = cVar8;
                                                                            String str11111118 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference111116 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference111116.set(cVar2);
                                                                            }
                                                                            Unit unit111115 = Unit.f62964a;
                                                                            r11 = r12;
                                                                        }
                                                                    } else {
                                                                        arrayList.size();
                                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                        if (mediaLibraryD0 != null) {
                                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        Mh.g gVarR111115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                        this.f7436a = r12;
                                                                        this.f7437b = arrayList;
                                                                        this.f7438c = 6;
                                                                        obj = P0.a(gVarR111115, this);
                                                                        if (obj != aVar) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = cVar8;
                                                                            String str11111119 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference111117 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference111117.set(cVar2);
                                                                            }
                                                                            Unit unit111116 = Unit.f62964a;
                                                                            r11 = r12;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    this.f7436a = cVar4;
                                                    this.f7438c = 3;
                                                    cVar5 = cVar4;
                                                    if (interfaceC1721r0.L(this) != aVar) {
                                                        String str111122 = dVar.f7402g;
                                                        j10 = dVar.f7413s;
                                                        cVar6 = cVar5;
                                                        if (j10 != null) {
                                                            String str111111110 = dVar.f7402g;
                                                            H.g(dVar.f7396a);
                                                            C1727u0.m(dVar.f7406k);
                                                            C1727u0.m(dVar.l);
                                                            C1727u0.m(dVar.f7405j);
                                                            strD = dVar.d();
                                                            if (strD != null) {
                                                                dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                            }
                                                            Thread.currentThread().getName();
                                                            if (!dVar.f7399d) {
                                                                str = null;
                                                                r12 = cVar6;
                                                                if (!dVar.f7399d) {
                                                                }
                                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                                if (str == null) {
                                                                    d.O(dVar, arrayList);
                                                                    if (dVar.T()) {
                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                    }
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR111116 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR111116, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str111111111 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference111118 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference111118.set(cVar2);
                                                                        }
                                                                        Unit unit111117 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                } else {
                                                                    arrayList.size();
                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                    if (mediaLibraryD0 != null) {
                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                    }
                                                                    Mh.g gVarR111117 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                    this.f7436a = r12;
                                                                    this.f7437b = arrayList;
                                                                    this.f7438c = 6;
                                                                    obj = P0.a(gVarR111117, this);
                                                                    if (obj != aVar) {
                                                                        r10 = r12;
                                                                        arrayList2 = arrayList;
                                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                        r12 = cVar8;
                                                                        String str111111112 = dVar.f7402g;
                                                                        Thread.currentThread().getName();
                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                            sVMediaError = r12.f37816a;
                                                                            if (sVMediaError != null) {
                                                                                aVarCode = sVMediaError.code();
                                                                            } else {
                                                                                aVarCode = null;
                                                                            }
                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                z10 = false;
                                                                            }
                                                                            AtomicReference<J9.a.c> atomicReference111119 = dVar.w;
                                                                            if (z10) {
                                                                                cVar2 = J9.a.c.SAVED;
                                                                            } else {
                                                                                cVar2 = J9.a.c.IDLE;
                                                                            }
                                                                            atomicReference111119.set(cVar2);
                                                                        }
                                                                        Unit unit111118 = Unit.f62964a;
                                                                        r11 = r12;
                                                                    }
                                                                }
                                                                break;
                                                            } else {
                                                                this.f7436a = cVar6;
                                                                this.f7438c = 5;
                                                                obj = d.N(dVar, this);
                                                                cVar7 = cVar6;
                                                                if (obj != aVar) {
                                                                    str = (String) obj;
                                                                    r12 = cVar7;
                                                                    if (!dVar.f7399d) {
                                                                    }
                                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                                    if (str == null) {
                                                                        d.O(dVar, arrayList);
                                                                        if (dVar.T()) {
                                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                                        }
                                                                        arrayList.size();
                                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                        if (mediaLibraryD0 != null) {
                                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        Mh.g gVarR111118 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                        this.f7436a = r12;
                                                                        this.f7437b = arrayList;
                                                                        this.f7438c = 6;
                                                                        obj = P0.a(gVarR111118, this);
                                                                        if (obj != aVar) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = cVar8;
                                                                            String str111111113 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference1111110 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference1111110.set(cVar2);
                                                                            }
                                                                            Unit unit111119 = Unit.f62964a;
                                                                            r11 = r12;
                                                                        }
                                                                    } else {
                                                                        arrayList.size();
                                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                        if (mediaLibraryD0 != null) {
                                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        Mh.g gVarR111119 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                        this.f7436a = r12;
                                                                        this.f7437b = arrayList;
                                                                        this.f7438c = 6;
                                                                        obj = P0.a(gVarR111119, this);
                                                                        if (obj != aVar) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = cVar8;
                                                                            String str111111114 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference1111111 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference1111111.set(cVar2);
                                                                            }
                                                                            Unit unit1111110 = Unit.f62964a;
                                                                            r11 = r12;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            this.f7436a = cVar5;
                                                            this.f7438c = 4;
                                                            cVar6 = cVar5;
                                                            if (j10.L(this) != aVar) {
                                                                String str111111115 = dVar.f7402g;
                                                                H.g(dVar.f7396a);
                                                                C1727u0.m(dVar.f7406k);
                                                                C1727u0.m(dVar.l);
                                                                C1727u0.m(dVar.f7405j);
                                                                strD = dVar.d();
                                                                if (strD != null && strD.length() > 0) {
                                                                    dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                                }
                                                                Thread.currentThread().getName();
                                                                if (!dVar.f7399d) {
                                                                    str = null;
                                                                    r12 = cVar6;
                                                                    if (!dVar.f7399d) {
                                                                    }
                                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                                    if (str == null) {
                                                                        d.O(dVar, arrayList);
                                                                        if (dVar.T()) {
                                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                                        }
                                                                        arrayList.size();
                                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                        if (mediaLibraryD0 != null) {
                                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        Mh.g gVarR1111110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                        this.f7436a = r12;
                                                                        this.f7437b = arrayList;
                                                                        this.f7438c = 6;
                                                                        obj = P0.a(gVarR1111110, this);
                                                                        if (obj != aVar) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = cVar8;
                                                                            String str111111116 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference1111112 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference1111112.set(cVar2);
                                                                            }
                                                                            Unit unit1111111 = Unit.f62964a;
                                                                            r11 = r12;
                                                                        }
                                                                    } else {
                                                                        arrayList.size();
                                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                        if (mediaLibraryD0 != null) {
                                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                        }
                                                                        Mh.g gVarR1111111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                        this.f7436a = r12;
                                                                        this.f7437b = arrayList;
                                                                        this.f7438c = 6;
                                                                        obj = P0.a(gVarR1111111, this);
                                                                        if (obj != aVar) {
                                                                            r10 = r12;
                                                                            arrayList2 = arrayList;
                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                            r12 = cVar8;
                                                                            String str111111117 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference1111113 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference1111113.set(cVar2);
                                                                            }
                                                                            Unit unit1111112 = Unit.f62964a;
                                                                            r11 = r12;
                                                                        }
                                                                    }
                                                                    break;
                                                                } else {
                                                                    this.f7436a = cVar6;
                                                                    this.f7438c = 5;
                                                                    obj = d.N(dVar, this);
                                                                    cVar7 = cVar6;
                                                                    if (obj != aVar) {
                                                                        str = (String) obj;
                                                                        r12 = cVar7;
                                                                        if (!dVar.f7399d && str == null) {
                                                                            d.U("save() collaborative playlist NOT saved: the signed-in user has no social profile id");
                                                                            Ee.f.b(dVar.f7401f, "save() collaborative playlist NOT saved: the signed-in user has no social profile id", K6.a.SESSION, 12);
                                                                            cVar = new com.apple.android.medialibrary.results.c(new SVMediaError(SVMediaError.a.InvalidEntity));
                                                                            r12 = cVar;
                                                                            String str111111118 = dVar.f7402g;
                                                                            Thread.currentThread().getName();
                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                sVMediaError = r12.f37816a;
                                                                                if (sVMediaError != null) {
                                                                                    aVarCode = sVMediaError.code();
                                                                                } else {
                                                                                    aVarCode = null;
                                                                                }
                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                    z10 = false;
                                                                                }
                                                                                AtomicReference<J9.a.c> atomicReference1111114 = dVar.w;
                                                                                if (z10) {
                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                } else {
                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                }
                                                                                atomicReference1111114.set(cVar2);
                                                                            }
                                                                            Unit unit1111113 = Unit.f62964a;
                                                                            r11 = r12;
                                                                        } else {
                                                                            arrayList = new ArrayList(dVar.f7403h.c());
                                                                            if (str == null) {
                                                                                d.O(dVar, arrayList);
                                                                                try {
                                                                                    if (dVar.T()) {
                                                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                                                    }
                                                                                    arrayList.size();
                                                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                                    if (mediaLibraryD0 != null) {
                                                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                                    }
                                                                                    try {
                                                                                        Mh.g gVarR1111112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                                        this.f7436a = r12;
                                                                                        this.f7437b = arrayList;
                                                                                        this.f7438c = 6;
                                                                                        obj = P0.a(gVarR1111112, this);
                                                                                        if (obj != aVar) {
                                                                                            r10 = r12;
                                                                                            arrayList2 = arrayList;
                                                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                                            try {
                                                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                                                r12 = cVar8;
                                                                                            } catch (Exception e10) {
                                                                                                e = e10;
                                                                                                r10 = cVar8;
                                                                                                try {
                                                                                                    dVar.w.set(J9.a.c.IDLE);
                                                                                                    e.toString();
                                                                                                    d.U("exception while saving playlist " + e);
                                                                                                    cVar = r10;
                                                                                                    r12 = cVar;
                                                                                                } catch (Exception e11) {
                                                                                                    r12 = r10;
                                                                                                    e = e11;
                                                                                                    K.c(Log.e(dVar.f7402g, "exception in with context while saving playlist " + e));
                                                                                                    r11 = r12;
                                                                                                }
                                                                                            }
                                                                                            String str111111119 = dVar.f7402g;
                                                                                            Thread.currentThread().getName();
                                                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                                sVMediaError = r12.f37816a;
                                                                                                if (sVMediaError != null) {
                                                                                                    aVarCode = sVMediaError.code();
                                                                                                } else {
                                                                                                    aVarCode = null;
                                                                                                }
                                                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                                                    z10 = false;
                                                                                                }
                                                                                                AtomicReference<J9.a.c> atomicReference1111115 = dVar.w;
                                                                                                if (z10) {
                                                                                                    cVar2 = J9.a.c.SAVED;
                                                                                                } else {
                                                                                                    cVar2 = J9.a.c.IDLE;
                                                                                                }
                                                                                                atomicReference1111115.set(cVar2);
                                                                                            }
                                                                                            Unit unit1111114 = Unit.f62964a;
                                                                                            r11 = r12;
                                                                                        }
                                                                                    } catch (Exception e12) {
                                                                                        e = e12;
                                                                                        e = e;
                                                                                        r10 = r12;
                                                                                        dVar.w.set(J9.a.c.IDLE);
                                                                                        e.toString();
                                                                                        d.U("exception while saving playlist " + e);
                                                                                        cVar = r10;
                                                                                        r12 = cVar;
                                                                                        String str1111111110 = dVar.f7402g;
                                                                                        Thread.currentThread().getName();
                                                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                            sVMediaError = r12.f37816a;
                                                                                            if (sVMediaError != null) {
                                                                                                aVarCode = sVMediaError.code();
                                                                                            } else {
                                                                                                aVarCode = null;
                                                                                            }
                                                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                                                z10 = false;
                                                                                            }
                                                                                            AtomicReference<J9.a.c> atomicReference1111116 = dVar.w;
                                                                                            if (z10) {
                                                                                                cVar2 = J9.a.c.SAVED;
                                                                                            } else {
                                                                                                cVar2 = J9.a.c.IDLE;
                                                                                            }
                                                                                            atomicReference1111116.set(cVar2);
                                                                                        }
                                                                                        Unit unit1111115 = Unit.f62964a;
                                                                                        r11 = r12;
                                                                                        String str24 = dVar.f7402g;
                                                                                        SVMediaError sVMediaError2 = r11.f37816a;
                                                                                        Objects.toString(sVMediaError2 != null ? sVMediaError2.code() : null);
                                                                                        return r11;
                                                                                    }
                                                                                } catch (Exception e13) {
                                                                                    e = e13;
                                                                                    e = e;
                                                                                    r10 = r12;
                                                                                    dVar.w.set(J9.a.c.IDLE);
                                                                                    e.toString();
                                                                                    d.U("exception while saving playlist " + e);
                                                                                    cVar = r10;
                                                                                    r12 = cVar;
                                                                                    String str1111111111 = dVar.f7402g;
                                                                                    Thread.currentThread().getName();
                                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                        sVMediaError = r12.f37816a;
                                                                                        if (sVMediaError != null) {
                                                                                            aVarCode = sVMediaError.code();
                                                                                        } else {
                                                                                            aVarCode = null;
                                                                                        }
                                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                                            z10 = false;
                                                                                        }
                                                                                        AtomicReference<J9.a.c> atomicReference1111117 = dVar.w;
                                                                                        if (z10) {
                                                                                            cVar2 = J9.a.c.SAVED;
                                                                                        } else {
                                                                                            cVar2 = J9.a.c.IDLE;
                                                                                        }
                                                                                        atomicReference1111117.set(cVar2);
                                                                                    }
                                                                                    Unit unit1111116 = Unit.f62964a;
                                                                                    r11 = r12;
                                                                                    String str25 = dVar.f7402g;
                                                                                    SVMediaError sVMediaError3 = r11.f37816a;
                                                                                    Objects.toString(sVMediaError3 != null ? sVMediaError3.code() : null);
                                                                                    return r11;
                                                                                }
                                                                            } else {
                                                                                arrayList.size();
                                                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                                                if (mediaLibraryD0 != null) {
                                                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                                                }
                                                                                Mh.g gVarR1111113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                                                this.f7436a = r12;
                                                                                this.f7437b = arrayList;
                                                                                this.f7438c = 6;
                                                                                obj = P0.a(gVarR1111113, this);
                                                                                if (obj != aVar) {
                                                                                    r10 = r12;
                                                                                    arrayList2 = arrayList;
                                                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                                    r12 = cVar8;
                                                                                    String str1111111112 = dVar.f7402g;
                                                                                    Thread.currentThread().getName();
                                                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                                                        sVMediaError = r12.f37816a;
                                                                                        if (sVMediaError != null) {
                                                                                            aVarCode = sVMediaError.code();
                                                                                        } else {
                                                                                            aVarCode = null;
                                                                                        }
                                                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                                                            z10 = false;
                                                                                        }
                                                                                        AtomicReference<J9.a.c> atomicReference1111118 = dVar.w;
                                                                                        if (z10) {
                                                                                            cVar2 = J9.a.c.SAVED;
                                                                                        } else {
                                                                                            cVar2 = J9.a.c.IDLE;
                                                                                        }
                                                                                        atomicReference1111118.set(cVar2);
                                                                                    }
                                                                                    Unit unit1111117 = Unit.f62964a;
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
                                return aVar;
                            }
                            String str26 = "save error, state = " + dVar.w;
                            com.apple.android.medialibrary.results.c cVar10 = cVar9;
                            if (dVar.w.get() == J9.a.c.SAVING) {
                                str26 = "save error because there is already a saving playlist task in progress";
                                cVar10 = new com.apple.android.medialibrary.results.c(new SVMediaError(SVMediaError.a.SavingPlaylistBusy));
                            }
                            K.c(Log.d(dVar.f7402g, str26));
                            r11 = cVar10;
                            String str27 = dVar.f7402g;
                            SVMediaError sVMediaError4 = r11.f37816a;
                            Objects.toString(sVMediaError4 != null ? sVMediaError4.code() : null);
                            return r11;
                        case 1:
                            com.apple.android.medialibrary.results.c cVar11 = this.f7436a;
                            p020ai.r.b(obj);
                            cVar3 = cVar11;
                            String str28 = dVar.f7402g;
                            abstractC1687a = dVar.f7414t;
                            cVar4 = cVar3;
                            if (abstractC1687a != null) {
                                this.f7436a = cVar3;
                                this.f7438c = 2;
                                cVar4 = cVar3;
                                if (abstractC1687a.L(this) != aVar) {
                                    String str29 = dVar.f7402g;
                                    interfaceC1721r0 = dVar.f7415u;
                                    cVar5 = cVar4;
                                    if (interfaceC1721r0 != null) {
                                        this.f7436a = cVar4;
                                        this.f7438c = 3;
                                        cVar5 = cVar4;
                                        if (interfaceC1721r0.L(this) != aVar) {
                                            String str111123 = dVar.f7402g;
                                            j10 = dVar.f7413s;
                                            cVar6 = cVar5;
                                            if (j10 != null) {
                                                this.f7436a = cVar5;
                                                this.f7438c = 4;
                                                cVar6 = cVar5;
                                                if (j10.L(this) != aVar) {
                                                    String str1111111113 = dVar.f7402g;
                                                    H.g(dVar.f7396a);
                                                    C1727u0.m(dVar.f7406k);
                                                    C1727u0.m(dVar.l);
                                                    C1727u0.m(dVar.f7405j);
                                                    strD = dVar.d();
                                                    if (strD != null) {
                                                        dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                    }
                                                    Thread.currentThread().getName();
                                                    if (!dVar.f7399d) {
                                                        str = null;
                                                        r12 = cVar6;
                                                        if (!dVar.f7399d) {
                                                        }
                                                        arrayList = new ArrayList(dVar.f7403h.c());
                                                        if (str == null) {
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR1111114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR1111114, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str1111111114 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference1111119 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference1111119.set(cVar2);
                                                                }
                                                                Unit unit1111118 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                            break;
                                                        } else {
                                                            d.O(dVar, arrayList);
                                                            if (dVar.T()) {
                                                                dVar.f7407m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR1111115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR1111115, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str1111111115 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference11111110 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference11111110.set(cVar2);
                                                                }
                                                                Unit unit1111119 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                        String str210 = dVar.f7402g;
                                                        SVMediaError sVMediaError5 = r11.f37816a;
                                                        Objects.toString(sVMediaError5 != null ? sVMediaError5.code() : null);
                                                        return r11;
                                                    }
                                                    this.f7436a = cVar6;
                                                    this.f7438c = 5;
                                                    obj = d.N(dVar, this);
                                                    cVar7 = cVar6;
                                                    if (obj != aVar) {
                                                        str = (String) obj;
                                                        r12 = cVar7;
                                                        if (!dVar.f7399d) {
                                                        }
                                                        arrayList = new ArrayList(dVar.f7403h.c());
                                                        if (str == null) {
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR1111116 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR1111116, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str1111111116 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference11111111 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference11111111.set(cVar2);
                                                                }
                                                                Unit unit11111110 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                            break;
                                                        } else {
                                                            d.O(dVar, arrayList);
                                                            if (dVar.T()) {
                                                                dVar.f7407m.get().setSocialProfileID(str);
                                                            }
                                                            arrayList.size();
                                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                            if (mediaLibraryD0 != null) {
                                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                            }
                                                            Mh.g gVarR1111117 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                            this.f7436a = r12;
                                                            this.f7437b = arrayList;
                                                            this.f7438c = 6;
                                                            obj = P0.a(gVarR1111117, this);
                                                            if (obj != aVar) {
                                                                r10 = r12;
                                                                arrayList2 = arrayList;
                                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                                r12 = cVar8;
                                                                String str1111111117 = dVar.f7402g;
                                                                Thread.currentThread().getName();
                                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                                    sVMediaError = r12.f37816a;
                                                                    if (sVMediaError != null) {
                                                                        aVarCode = sVMediaError.code();
                                                                    } else {
                                                                        aVarCode = null;
                                                                    }
                                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                                        z10 = false;
                                                                    }
                                                                    AtomicReference<J9.a.c> atomicReference11111112 = dVar.w;
                                                                    if (z10) {
                                                                        cVar2 = J9.a.c.SAVED;
                                                                    } else {
                                                                        cVar2 = J9.a.c.IDLE;
                                                                    }
                                                                    atomicReference11111112.set(cVar2);
                                                                }
                                                                Unit unit11111111 = Unit.f62964a;
                                                                r11 = r12;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                        String str211 = dVar.f7402g;
                                                        SVMediaError sVMediaError6 = r11.f37816a;
                                                        Objects.toString(sVMediaError6 != null ? sVMediaError6.code() : null);
                                                        return r11;
                                                    }
                                                }
                                            } else {
                                                String str1111111118 = dVar.f7402g;
                                                H.g(dVar.f7396a);
                                                C1727u0.m(dVar.f7406k);
                                                C1727u0.m(dVar.l);
                                                C1727u0.m(dVar.f7405j);
                                                strD = dVar.d();
                                                if (strD != null) {
                                                    dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                }
                                                Thread.currentThread().getName();
                                                if (!dVar.f7399d) {
                                                    str = null;
                                                    r12 = cVar6;
                                                    if (!dVar.f7399d) {
                                                    }
                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR1111118 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR1111118, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str1111111119 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference11111113 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference11111113.set(cVar2);
                                                            }
                                                            Unit unit11111112 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        d.O(dVar, arrayList);
                                                        if (dVar.T()) {
                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR1111119 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR1111119, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str11111111110 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference11111114 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference11111114.set(cVar2);
                                                            }
                                                            Unit unit11111113 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str212 = dVar.f7402g;
                                                    SVMediaError sVMediaError7 = r11.f37816a;
                                                    Objects.toString(sVMediaError7 != null ? sVMediaError7.code() : null);
                                                    return r11;
                                                }
                                                this.f7436a = cVar6;
                                                this.f7438c = 5;
                                                obj = d.N(dVar, this);
                                                cVar7 = cVar6;
                                                if (obj != aVar) {
                                                    str = (String) obj;
                                                    r12 = cVar7;
                                                    if (!dVar.f7399d) {
                                                    }
                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR11111110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR11111110, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str11111111111 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference11111115 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference11111115.set(cVar2);
                                                            }
                                                            Unit unit11111114 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        d.O(dVar, arrayList);
                                                        if (dVar.T()) {
                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR11111111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR11111111, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str11111111112 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference11111116 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference11111116.set(cVar2);
                                                            }
                                                            Unit unit11111115 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str213 = dVar.f7402g;
                                                    SVMediaError sVMediaError8 = r11.f37816a;
                                                    Objects.toString(sVMediaError8 != null ? sVMediaError8.code() : null);
                                                    return r11;
                                                }
                                            }
                                        }
                                    } else {
                                        String str111124 = dVar.f7402g;
                                        j10 = dVar.f7413s;
                                        cVar6 = cVar5;
                                        if (j10 != null) {
                                            this.f7436a = cVar5;
                                            this.f7438c = 4;
                                            cVar6 = cVar5;
                                            if (j10.L(this) != aVar) {
                                                String str11111111113 = dVar.f7402g;
                                                H.g(dVar.f7396a);
                                                C1727u0.m(dVar.f7406k);
                                                C1727u0.m(dVar.l);
                                                C1727u0.m(dVar.f7405j);
                                                strD = dVar.d();
                                                if (strD != null) {
                                                    dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                }
                                                Thread.currentThread().getName();
                                                if (!dVar.f7399d) {
                                                    str = null;
                                                    r12 = cVar6;
                                                    if (!dVar.f7399d) {
                                                    }
                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR11111112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR11111112, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str11111111114 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference11111117 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference11111117.set(cVar2);
                                                            }
                                                            Unit unit11111116 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        d.O(dVar, arrayList);
                                                        if (dVar.T()) {
                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR11111113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR11111113, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str11111111115 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference11111118 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference11111118.set(cVar2);
                                                            }
                                                            Unit unit11111117 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str214 = dVar.f7402g;
                                                    SVMediaError sVMediaError9 = r11.f37816a;
                                                    Objects.toString(sVMediaError9 != null ? sVMediaError9.code() : null);
                                                    return r11;
                                                }
                                                this.f7436a = cVar6;
                                                this.f7438c = 5;
                                                obj = d.N(dVar, this);
                                                cVar7 = cVar6;
                                                if (obj != aVar) {
                                                    str = (String) obj;
                                                    r12 = cVar7;
                                                    if (!dVar.f7399d) {
                                                    }
                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR11111114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR11111114, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str11111111116 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference11111119 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference11111119.set(cVar2);
                                                            }
                                                            Unit unit11111118 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        d.O(dVar, arrayList);
                                                        if (dVar.T()) {
                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR11111115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR11111115, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str11111111117 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference111111110 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference111111110.set(cVar2);
                                                            }
                                                            Unit unit11111119 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str215 = dVar.f7402g;
                                                    SVMediaError sVMediaError10 = r11.f37816a;
                                                    Objects.toString(sVMediaError10 != null ? sVMediaError10.code() : null);
                                                    return r11;
                                                }
                                            }
                                        } else {
                                            String str11111111118 = dVar.f7402g;
                                            H.g(dVar.f7396a);
                                            C1727u0.m(dVar.f7406k);
                                            C1727u0.m(dVar.l);
                                            C1727u0.m(dVar.f7405j);
                                            strD = dVar.d();
                                            if (strD != null) {
                                                dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                            }
                                            Thread.currentThread().getName();
                                            if (!dVar.f7399d) {
                                                str = null;
                                                r12 = cVar6;
                                                if (!dVar.f7399d) {
                                                }
                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR11111116 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR11111116, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str11111111119 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference111111111 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference111111111.set(cVar2);
                                                        }
                                                        Unit unit111111110 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    d.O(dVar, arrayList);
                                                    if (dVar.T()) {
                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR11111117 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR11111117, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str111111111110 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference111111112 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference111111112.set(cVar2);
                                                        }
                                                        Unit unit111111111 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str216 = dVar.f7402g;
                                                SVMediaError sVMediaError11 = r11.f37816a;
                                                Objects.toString(sVMediaError11 != null ? sVMediaError11.code() : null);
                                                return r11;
                                            }
                                            this.f7436a = cVar6;
                                            this.f7438c = 5;
                                            obj = d.N(dVar, this);
                                            cVar7 = cVar6;
                                            if (obj != aVar) {
                                                str = (String) obj;
                                                r12 = cVar7;
                                                if (!dVar.f7399d) {
                                                }
                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR11111118 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR11111118, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str111111111111 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference111111113 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference111111113.set(cVar2);
                                                        }
                                                        Unit unit111111112 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    d.O(dVar, arrayList);
                                                    if (dVar.T()) {
                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR11111119 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR11111119, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str111111111112 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference111111114 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference111111114.set(cVar2);
                                                        }
                                                        Unit unit111111113 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str217 = dVar.f7402g;
                                                SVMediaError sVMediaError12 = r11.f37816a;
                                                Objects.toString(sVMediaError12 != null ? sVMediaError12.code() : null);
                                                return r11;
                                            }
                                        }
                                    }
                                }
                            } else {
                                String str218 = dVar.f7402g;
                                interfaceC1721r0 = dVar.f7415u;
                                cVar5 = cVar4;
                                if (interfaceC1721r0 != null) {
                                    this.f7436a = cVar4;
                                    this.f7438c = 3;
                                    cVar5 = cVar4;
                                    if (interfaceC1721r0.L(this) != aVar) {
                                        String str111125 = dVar.f7402g;
                                        j10 = dVar.f7413s;
                                        cVar6 = cVar5;
                                        if (j10 != null) {
                                            this.f7436a = cVar5;
                                            this.f7438c = 4;
                                            cVar6 = cVar5;
                                            if (j10.L(this) != aVar) {
                                                String str111111111113 = dVar.f7402g;
                                                H.g(dVar.f7396a);
                                                C1727u0.m(dVar.f7406k);
                                                C1727u0.m(dVar.l);
                                                C1727u0.m(dVar.f7405j);
                                                strD = dVar.d();
                                                if (strD != null) {
                                                    dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                                }
                                                Thread.currentThread().getName();
                                                if (!dVar.f7399d) {
                                                    str = null;
                                                    r12 = cVar6;
                                                    if (!dVar.f7399d) {
                                                    }
                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR111111110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR111111110, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str111111111114 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference111111115 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference111111115.set(cVar2);
                                                            }
                                                            Unit unit111111114 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        d.O(dVar, arrayList);
                                                        if (dVar.T()) {
                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR111111111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR111111111, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str111111111115 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference111111116 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference111111116.set(cVar2);
                                                            }
                                                            Unit unit111111115 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str219 = dVar.f7402g;
                                                    SVMediaError sVMediaError13 = r11.f37816a;
                                                    Objects.toString(sVMediaError13 != null ? sVMediaError13.code() : null);
                                                    return r11;
                                                }
                                                this.f7436a = cVar6;
                                                this.f7438c = 5;
                                                obj = d.N(dVar, this);
                                                cVar7 = cVar6;
                                                if (obj != aVar) {
                                                    str = (String) obj;
                                                    r12 = cVar7;
                                                    if (!dVar.f7399d) {
                                                    }
                                                    arrayList = new ArrayList(dVar.f7403h.c());
                                                    if (str == null) {
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR111111112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR111111112, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str111111111116 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference111111117 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference111111117.set(cVar2);
                                                            }
                                                            Unit unit111111116 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                    } else {
                                                        d.O(dVar, arrayList);
                                                        if (dVar.T()) {
                                                            dVar.f7407m.get().setSocialProfileID(str);
                                                        }
                                                        arrayList.size();
                                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                        if (mediaLibraryD0 != null) {
                                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                        }
                                                        Mh.g gVarR111111113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                        this.f7436a = r12;
                                                        this.f7437b = arrayList;
                                                        this.f7438c = 6;
                                                        obj = P0.a(gVarR111111113, this);
                                                        if (obj != aVar) {
                                                            r10 = r12;
                                                            arrayList2 = arrayList;
                                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                            r12 = cVar8;
                                                            String str111111111117 = dVar.f7402g;
                                                            Thread.currentThread().getName();
                                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                                sVMediaError = r12.f37816a;
                                                                if (sVMediaError != null) {
                                                                    aVarCode = sVMediaError.code();
                                                                } else {
                                                                    aVarCode = null;
                                                                }
                                                                if (aVarCode != SVMediaError.a.NoError) {
                                                                    z10 = false;
                                                                }
                                                                AtomicReference<J9.a.c> atomicReference111111118 = dVar.w;
                                                                if (z10) {
                                                                    cVar2 = J9.a.c.SAVED;
                                                                } else {
                                                                    cVar2 = J9.a.c.IDLE;
                                                                }
                                                                atomicReference111111118.set(cVar2);
                                                            }
                                                            Unit unit111111117 = Unit.f62964a;
                                                            r11 = r12;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    String str2110 = dVar.f7402g;
                                                    SVMediaError sVMediaError14 = r11.f37816a;
                                                    Objects.toString(sVMediaError14 != null ? sVMediaError14.code() : null);
                                                    return r11;
                                                }
                                            }
                                        } else {
                                            String str111111111118 = dVar.f7402g;
                                            H.g(dVar.f7396a);
                                            C1727u0.m(dVar.f7406k);
                                            C1727u0.m(dVar.l);
                                            C1727u0.m(dVar.f7405j);
                                            strD = dVar.d();
                                            if (strD != null) {
                                                dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                            }
                                            Thread.currentThread().getName();
                                            if (!dVar.f7399d) {
                                                str = null;
                                                r12 = cVar6;
                                                if (!dVar.f7399d) {
                                                }
                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR111111114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR111111114, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str111111111119 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference111111119 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference111111119.set(cVar2);
                                                        }
                                                        Unit unit111111118 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    d.O(dVar, arrayList);
                                                    if (dVar.T()) {
                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR111111115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR111111115, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str1111111111110 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference1111111110 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference1111111110.set(cVar2);
                                                        }
                                                        Unit unit111111119 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2111 = dVar.f7402g;
                                                SVMediaError sVMediaError15 = r11.f37816a;
                                                Objects.toString(sVMediaError15 != null ? sVMediaError15.code() : null);
                                                return r11;
                                            }
                                            this.f7436a = cVar6;
                                            this.f7438c = 5;
                                            obj = d.N(dVar, this);
                                            cVar7 = cVar6;
                                            if (obj != aVar) {
                                                str = (String) obj;
                                                r12 = cVar7;
                                                if (!dVar.f7399d) {
                                                }
                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR111111116 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR111111116, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str1111111111111 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference1111111111 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference1111111111.set(cVar2);
                                                        }
                                                        Unit unit1111111110 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    d.O(dVar, arrayList);
                                                    if (dVar.T()) {
                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR111111117 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR111111117, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str1111111111112 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference1111111112 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference1111111112.set(cVar2);
                                                        }
                                                        Unit unit1111111111 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2112 = dVar.f7402g;
                                                SVMediaError sVMediaError16 = r11.f37816a;
                                                Objects.toString(sVMediaError16 != null ? sVMediaError16.code() : null);
                                                return r11;
                                            }
                                        }
                                    }
                                } else {
                                    String str111126 = dVar.f7402g;
                                    j10 = dVar.f7413s;
                                    cVar6 = cVar5;
                                    if (j10 != null) {
                                        this.f7436a = cVar5;
                                        this.f7438c = 4;
                                        cVar6 = cVar5;
                                        if (j10.L(this) != aVar) {
                                            String str1111111111113 = dVar.f7402g;
                                            H.g(dVar.f7396a);
                                            C1727u0.m(dVar.f7406k);
                                            C1727u0.m(dVar.l);
                                            C1727u0.m(dVar.f7405j);
                                            strD = dVar.d();
                                            if (strD != null) {
                                                dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                            }
                                            Thread.currentThread().getName();
                                            if (!dVar.f7399d) {
                                                str = null;
                                                r12 = cVar6;
                                                if (!dVar.f7399d) {
                                                }
                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR111111118 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR111111118, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str1111111111114 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference1111111113 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference1111111113.set(cVar2);
                                                        }
                                                        Unit unit1111111112 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    d.O(dVar, arrayList);
                                                    if (dVar.T()) {
                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR111111119 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR111111119, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str1111111111115 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference1111111114 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference1111111114.set(cVar2);
                                                        }
                                                        Unit unit1111111113 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2113 = dVar.f7402g;
                                                SVMediaError sVMediaError17 = r11.f37816a;
                                                Objects.toString(sVMediaError17 != null ? sVMediaError17.code() : null);
                                                return r11;
                                            }
                                            this.f7436a = cVar6;
                                            this.f7438c = 5;
                                            obj = d.N(dVar, this);
                                            cVar7 = cVar6;
                                            if (obj != aVar) {
                                                str = (String) obj;
                                                r12 = cVar7;
                                                if (!dVar.f7399d) {
                                                }
                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR1111111110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR1111111110, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str1111111111116 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference1111111115 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference1111111115.set(cVar2);
                                                        }
                                                        Unit unit1111111114 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    d.O(dVar, arrayList);
                                                    if (dVar.T()) {
                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR1111111111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR1111111111, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str1111111111117 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference1111111116 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference1111111116.set(cVar2);
                                                        }
                                                        Unit unit1111111115 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2114 = dVar.f7402g;
                                                SVMediaError sVMediaError18 = r11.f37816a;
                                                Objects.toString(sVMediaError18 != null ? sVMediaError18.code() : null);
                                                return r11;
                                            }
                                        }
                                    } else {
                                        String str1111111111118 = dVar.f7402g;
                                        H.g(dVar.f7396a);
                                        C1727u0.m(dVar.f7406k);
                                        C1727u0.m(dVar.l);
                                        C1727u0.m(dVar.f7405j);
                                        strD = dVar.d();
                                        if (strD != null) {
                                            dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                        }
                                        Thread.currentThread().getName();
                                        if (!dVar.f7399d) {
                                            str = null;
                                            r12 = cVar6;
                                            if (!dVar.f7399d) {
                                            }
                                            arrayList = new ArrayList(dVar.f7403h.c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR1111111112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR1111111112, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str1111111111119 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference1111111117 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference1111111117.set(cVar2);
                                                    }
                                                    Unit unit1111111116 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                d.O(dVar, arrayList);
                                                if (dVar.T()) {
                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR1111111113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR1111111113, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str11111111111110 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference1111111118 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference1111111118.set(cVar2);
                                                    }
                                                    Unit unit1111111117 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str2115 = dVar.f7402g;
                                            SVMediaError sVMediaError19 = r11.f37816a;
                                            Objects.toString(sVMediaError19 != null ? sVMediaError19.code() : null);
                                            return r11;
                                        }
                                        this.f7436a = cVar6;
                                        this.f7438c = 5;
                                        obj = d.N(dVar, this);
                                        cVar7 = cVar6;
                                        if (obj != aVar) {
                                            str = (String) obj;
                                            r12 = cVar7;
                                            if (!dVar.f7399d) {
                                            }
                                            arrayList = new ArrayList(dVar.f7403h.c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR1111111114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR1111111114, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str11111111111111 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference1111111119 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference1111111119.set(cVar2);
                                                    }
                                                    Unit unit1111111118 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                d.O(dVar, arrayList);
                                                if (dVar.T()) {
                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR1111111115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR1111111115, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str11111111111112 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference11111111110 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference11111111110.set(cVar2);
                                                    }
                                                    Unit unit1111111119 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str2116 = dVar.f7402g;
                                            SVMediaError sVMediaError110 = r11.f37816a;
                                            Objects.toString(sVMediaError110 != null ? sVMediaError110.code() : null);
                                            return r11;
                                        }
                                    }
                                }
                            }
                            return aVar;
                        case 2:
                            com.apple.android.medialibrary.results.c cVar12 = this.f7436a;
                            p020ai.r.b(obj);
                            cVar4 = cVar12;
                            String str2117 = dVar.f7402g;
                            interfaceC1721r0 = dVar.f7415u;
                            cVar5 = cVar4;
                            if (interfaceC1721r0 != null) {
                                this.f7436a = cVar4;
                                this.f7438c = 3;
                                cVar5 = cVar4;
                                if (interfaceC1721r0.L(this) != aVar) {
                                    String str111127 = dVar.f7402g;
                                    j10 = dVar.f7413s;
                                    cVar6 = cVar5;
                                    if (j10 != null) {
                                        this.f7436a = cVar5;
                                        this.f7438c = 4;
                                        cVar6 = cVar5;
                                        if (j10.L(this) != aVar) {
                                            String str11111111111113 = dVar.f7402g;
                                            H.g(dVar.f7396a);
                                            C1727u0.m(dVar.f7406k);
                                            C1727u0.m(dVar.l);
                                            C1727u0.m(dVar.f7405j);
                                            strD = dVar.d();
                                            if (strD != null) {
                                                dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                            }
                                            Thread.currentThread().getName();
                                            if (!dVar.f7399d) {
                                                str = null;
                                                r12 = cVar6;
                                                if (!dVar.f7399d) {
                                                }
                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR1111111116 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR1111111116, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str11111111111114 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference11111111111 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference11111111111.set(cVar2);
                                                        }
                                                        Unit unit11111111110 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    d.O(dVar, arrayList);
                                                    if (dVar.T()) {
                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR1111111117 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR1111111117, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str11111111111115 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference11111111112 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference11111111112.set(cVar2);
                                                        }
                                                        Unit unit11111111111 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2118 = dVar.f7402g;
                                                SVMediaError sVMediaError111 = r11.f37816a;
                                                Objects.toString(sVMediaError111 != null ? sVMediaError111.code() : null);
                                                return r11;
                                            }
                                            this.f7436a = cVar6;
                                            this.f7438c = 5;
                                            obj = d.N(dVar, this);
                                            cVar7 = cVar6;
                                            if (obj != aVar) {
                                                str = (String) obj;
                                                r12 = cVar7;
                                                if (!dVar.f7399d) {
                                                }
                                                arrayList = new ArrayList(dVar.f7403h.c());
                                                if (str == null) {
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR1111111118 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR1111111118, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str11111111111116 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference11111111113 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference11111111113.set(cVar2);
                                                        }
                                                        Unit unit11111111112 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                } else {
                                                    d.O(dVar, arrayList);
                                                    if (dVar.T()) {
                                                        dVar.f7407m.get().setSocialProfileID(str);
                                                    }
                                                    arrayList.size();
                                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                    if (mediaLibraryD0 != null) {
                                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                    }
                                                    Mh.g gVarR1111111119 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                    this.f7436a = r12;
                                                    this.f7437b = arrayList;
                                                    this.f7438c = 6;
                                                    obj = P0.a(gVarR1111111119, this);
                                                    if (obj != aVar) {
                                                        r10 = r12;
                                                        arrayList2 = arrayList;
                                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                        r12 = cVar8;
                                                        String str11111111111117 = dVar.f7402g;
                                                        Thread.currentThread().getName();
                                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                                            sVMediaError = r12.f37816a;
                                                            if (sVMediaError != null) {
                                                                aVarCode = sVMediaError.code();
                                                            } else {
                                                                aVarCode = null;
                                                            }
                                                            if (aVarCode != SVMediaError.a.NoError) {
                                                                z10 = false;
                                                            }
                                                            AtomicReference<J9.a.c> atomicReference11111111114 = dVar.w;
                                                            if (z10) {
                                                                cVar2 = J9.a.c.SAVED;
                                                            } else {
                                                                cVar2 = J9.a.c.IDLE;
                                                            }
                                                            atomicReference11111111114.set(cVar2);
                                                        }
                                                        Unit unit11111111113 = Unit.f62964a;
                                                        r11 = r12;
                                                    }
                                                    break;
                                                    break;
                                                }
                                                String str2119 = dVar.f7402g;
                                                SVMediaError sVMediaError112 = r11.f37816a;
                                                Objects.toString(sVMediaError112 != null ? sVMediaError112.code() : null);
                                                return r11;
                                            }
                                        }
                                    } else {
                                        String str11111111111118 = dVar.f7402g;
                                        H.g(dVar.f7396a);
                                        C1727u0.m(dVar.f7406k);
                                        C1727u0.m(dVar.l);
                                        C1727u0.m(dVar.f7405j);
                                        strD = dVar.d();
                                        if (strD != null) {
                                            dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                        }
                                        Thread.currentThread().getName();
                                        if (!dVar.f7399d) {
                                            str = null;
                                            r12 = cVar6;
                                            if (!dVar.f7399d) {
                                            }
                                            arrayList = new ArrayList(dVar.f7403h.c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR11111111110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR11111111110, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str11111111111119 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference11111111115 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference11111111115.set(cVar2);
                                                    }
                                                    Unit unit11111111114 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                d.O(dVar, arrayList);
                                                if (dVar.T()) {
                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR11111111111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR11111111111, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str111111111111110 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference11111111116 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference11111111116.set(cVar2);
                                                    }
                                                    Unit unit11111111115 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str21110 = dVar.f7402g;
                                            SVMediaError sVMediaError113 = r11.f37816a;
                                            Objects.toString(sVMediaError113 != null ? sVMediaError113.code() : null);
                                            return r11;
                                        }
                                        this.f7436a = cVar6;
                                        this.f7438c = 5;
                                        obj = d.N(dVar, this);
                                        cVar7 = cVar6;
                                        if (obj != aVar) {
                                            str = (String) obj;
                                            r12 = cVar7;
                                            if (!dVar.f7399d) {
                                            }
                                            arrayList = new ArrayList(dVar.f7403h.c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR11111111112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR11111111112, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str111111111111111 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference11111111117 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference11111111117.set(cVar2);
                                                    }
                                                    Unit unit11111111116 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                d.O(dVar, arrayList);
                                                if (dVar.T()) {
                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR11111111113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR11111111113, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str111111111111112 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference11111111118 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference11111111118.set(cVar2);
                                                    }
                                                    Unit unit11111111117 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str21111 = dVar.f7402g;
                                            SVMediaError sVMediaError114 = r11.f37816a;
                                            Objects.toString(sVMediaError114 != null ? sVMediaError114.code() : null);
                                            return r11;
                                        }
                                    }
                                }
                            } else {
                                String str111128 = dVar.f7402g;
                                j10 = dVar.f7413s;
                                cVar6 = cVar5;
                                if (j10 != null) {
                                    this.f7436a = cVar5;
                                    this.f7438c = 4;
                                    cVar6 = cVar5;
                                    if (j10.L(this) != aVar) {
                                        String str111111111111113 = dVar.f7402g;
                                        H.g(dVar.f7396a);
                                        C1727u0.m(dVar.f7406k);
                                        C1727u0.m(dVar.l);
                                        C1727u0.m(dVar.f7405j);
                                        strD = dVar.d();
                                        if (strD != null) {
                                            dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                        }
                                        Thread.currentThread().getName();
                                        if (!dVar.f7399d) {
                                            str = null;
                                            r12 = cVar6;
                                            if (!dVar.f7399d) {
                                            }
                                            arrayList = new ArrayList(dVar.f7403h.c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR11111111114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR11111111114, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str111111111111114 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference11111111119 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference11111111119.set(cVar2);
                                                    }
                                                    Unit unit11111111118 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                d.O(dVar, arrayList);
                                                if (dVar.T()) {
                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR11111111115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR11111111115, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str111111111111115 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference111111111110 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference111111111110.set(cVar2);
                                                    }
                                                    Unit unit11111111119 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str21112 = dVar.f7402g;
                                            SVMediaError sVMediaError115 = r11.f37816a;
                                            Objects.toString(sVMediaError115 != null ? sVMediaError115.code() : null);
                                            return r11;
                                        }
                                        this.f7436a = cVar6;
                                        this.f7438c = 5;
                                        obj = d.N(dVar, this);
                                        cVar7 = cVar6;
                                        if (obj != aVar) {
                                            str = (String) obj;
                                            r12 = cVar7;
                                            if (!dVar.f7399d) {
                                            }
                                            arrayList = new ArrayList(dVar.f7403h.c());
                                            if (str == null) {
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR11111111116 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR11111111116, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str111111111111116 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference111111111111 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference111111111111.set(cVar2);
                                                    }
                                                    Unit unit111111111110 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                            } else {
                                                d.O(dVar, arrayList);
                                                if (dVar.T()) {
                                                    dVar.f7407m.get().setSocialProfileID(str);
                                                }
                                                arrayList.size();
                                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                                if (mediaLibraryD0 != null) {
                                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                                }
                                                Mh.g gVarR11111111117 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                                this.f7436a = r12;
                                                this.f7437b = arrayList;
                                                this.f7438c = 6;
                                                obj = P0.a(gVarR11111111117, this);
                                                if (obj != aVar) {
                                                    r10 = r12;
                                                    arrayList2 = arrayList;
                                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                    r12 = cVar8;
                                                    String str111111111111117 = dVar.f7402g;
                                                    Thread.currentThread().getName();
                                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                                        sVMediaError = r12.f37816a;
                                                        if (sVMediaError != null) {
                                                            aVarCode = sVMediaError.code();
                                                        } else {
                                                            aVarCode = null;
                                                        }
                                                        if (aVarCode != SVMediaError.a.NoError) {
                                                            z10 = false;
                                                        }
                                                        AtomicReference<J9.a.c> atomicReference111111111112 = dVar.w;
                                                        if (z10) {
                                                            cVar2 = J9.a.c.SAVED;
                                                        } else {
                                                            cVar2 = J9.a.c.IDLE;
                                                        }
                                                        atomicReference111111111112.set(cVar2);
                                                    }
                                                    Unit unit111111111111 = Unit.f62964a;
                                                    r11 = r12;
                                                }
                                                break;
                                                break;
                                            }
                                            String str21113 = dVar.f7402g;
                                            SVMediaError sVMediaError116 = r11.f37816a;
                                            Objects.toString(sVMediaError116 != null ? sVMediaError116.code() : null);
                                            return r11;
                                        }
                                    }
                                } else {
                                    String str111111111111118 = dVar.f7402g;
                                    H.g(dVar.f7396a);
                                    C1727u0.m(dVar.f7406k);
                                    C1727u0.m(dVar.l);
                                    C1727u0.m(dVar.f7405j);
                                    strD = dVar.d();
                                    if (strD != null) {
                                        dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                    }
                                    Thread.currentThread().getName();
                                    if (!dVar.f7399d) {
                                        str = null;
                                        r12 = cVar6;
                                        if (!dVar.f7399d) {
                                        }
                                        arrayList = new ArrayList(dVar.f7403h.c());
                                        if (str == null) {
                                            arrayList.size();
                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                            if (mediaLibraryD0 != null) {
                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                            }
                                            Mh.g gVarR11111111118 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                            this.f7436a = r12;
                                            this.f7437b = arrayList;
                                            this.f7438c = 6;
                                            obj = P0.a(gVarR11111111118, this);
                                            if (obj != aVar) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = cVar8;
                                                String str111111111111119 = dVar.f7402g;
                                                Thread.currentThread().getName();
                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                    sVMediaError = r12.f37816a;
                                                    if (sVMediaError != null) {
                                                        aVarCode = sVMediaError.code();
                                                    } else {
                                                        aVarCode = null;
                                                    }
                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<J9.a.c> atomicReference111111111113 = dVar.w;
                                                    if (z10) {
                                                        cVar2 = J9.a.c.SAVED;
                                                    } else {
                                                        cVar2 = J9.a.c.IDLE;
                                                    }
                                                    atomicReference111111111113.set(cVar2);
                                                }
                                                Unit unit111111111112 = Unit.f62964a;
                                                r11 = r12;
                                            }
                                            break;
                                        } else {
                                            d.O(dVar, arrayList);
                                            if (dVar.T()) {
                                                dVar.f7407m.get().setSocialProfileID(str);
                                            }
                                            arrayList.size();
                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                            if (mediaLibraryD0 != null) {
                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                            }
                                            Mh.g gVarR11111111119 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                            this.f7436a = r12;
                                            this.f7437b = arrayList;
                                            this.f7438c = 6;
                                            obj = P0.a(gVarR11111111119, this);
                                            if (obj != aVar) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = cVar8;
                                                String str1111111111111110 = dVar.f7402g;
                                                Thread.currentThread().getName();
                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                    sVMediaError = r12.f37816a;
                                                    if (sVMediaError != null) {
                                                        aVarCode = sVMediaError.code();
                                                    } else {
                                                        aVarCode = null;
                                                    }
                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<J9.a.c> atomicReference111111111114 = dVar.w;
                                                    if (z10) {
                                                        cVar2 = J9.a.c.SAVED;
                                                    } else {
                                                        cVar2 = J9.a.c.IDLE;
                                                    }
                                                    atomicReference111111111114.set(cVar2);
                                                }
                                                Unit unit111111111113 = Unit.f62964a;
                                                r11 = r12;
                                            }
                                            break;
                                            break;
                                        }
                                        String str21114 = dVar.f7402g;
                                        SVMediaError sVMediaError117 = r11.f37816a;
                                        Objects.toString(sVMediaError117 != null ? sVMediaError117.code() : null);
                                        return r11;
                                    }
                                    this.f7436a = cVar6;
                                    this.f7438c = 5;
                                    obj = d.N(dVar, this);
                                    cVar7 = cVar6;
                                    if (obj != aVar) {
                                        str = (String) obj;
                                        r12 = cVar7;
                                        if (!dVar.f7399d) {
                                        }
                                        arrayList = new ArrayList(dVar.f7403h.c());
                                        if (str == null) {
                                            arrayList.size();
                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                            if (mediaLibraryD0 != null) {
                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                            }
                                            Mh.g gVarR111111111110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                            this.f7436a = r12;
                                            this.f7437b = arrayList;
                                            this.f7438c = 6;
                                            obj = P0.a(gVarR111111111110, this);
                                            if (obj != aVar) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = cVar8;
                                                String str1111111111111111 = dVar.f7402g;
                                                Thread.currentThread().getName();
                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                    sVMediaError = r12.f37816a;
                                                    if (sVMediaError != null) {
                                                        aVarCode = sVMediaError.code();
                                                    } else {
                                                        aVarCode = null;
                                                    }
                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<J9.a.c> atomicReference111111111115 = dVar.w;
                                                    if (z10) {
                                                        cVar2 = J9.a.c.SAVED;
                                                    } else {
                                                        cVar2 = J9.a.c.IDLE;
                                                    }
                                                    atomicReference111111111115.set(cVar2);
                                                }
                                                Unit unit111111111114 = Unit.f62964a;
                                                r11 = r12;
                                            }
                                            break;
                                        } else {
                                            d.O(dVar, arrayList);
                                            if (dVar.T()) {
                                                dVar.f7407m.get().setSocialProfileID(str);
                                            }
                                            arrayList.size();
                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                            if (mediaLibraryD0 != null) {
                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                            }
                                            Mh.g gVarR111111111111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                            this.f7436a = r12;
                                            this.f7437b = arrayList;
                                            this.f7438c = 6;
                                            obj = P0.a(gVarR111111111111, this);
                                            if (obj != aVar) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = cVar8;
                                                String str1111111111111112 = dVar.f7402g;
                                                Thread.currentThread().getName();
                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                    sVMediaError = r12.f37816a;
                                                    if (sVMediaError != null) {
                                                        aVarCode = sVMediaError.code();
                                                    } else {
                                                        aVarCode = null;
                                                    }
                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<J9.a.c> atomicReference111111111116 = dVar.w;
                                                    if (z10) {
                                                        cVar2 = J9.a.c.SAVED;
                                                    } else {
                                                        cVar2 = J9.a.c.IDLE;
                                                    }
                                                    atomicReference111111111116.set(cVar2);
                                                }
                                                Unit unit111111111115 = Unit.f62964a;
                                                r11 = r12;
                                            }
                                            break;
                                            break;
                                        }
                                        String str21115 = dVar.f7402g;
                                        SVMediaError sVMediaError118 = r11.f37816a;
                                        Objects.toString(sVMediaError118 != null ? sVMediaError118.code() : null);
                                        return r11;
                                    }
                                }
                            }
                            return aVar;
                        case 3:
                            com.apple.android.medialibrary.results.c cVar13 = this.f7436a;
                            p020ai.r.b(obj);
                            cVar5 = cVar13;
                            String str111129 = dVar.f7402g;
                            j10 = dVar.f7413s;
                            cVar6 = cVar5;
                            if (j10 != null) {
                                this.f7436a = cVar5;
                                this.f7438c = 4;
                                cVar6 = cVar5;
                                if (j10.L(this) != aVar) {
                                    String str1111111111111113 = dVar.f7402g;
                                    H.g(dVar.f7396a);
                                    C1727u0.m(dVar.f7406k);
                                    C1727u0.m(dVar.l);
                                    C1727u0.m(dVar.f7405j);
                                    strD = dVar.d();
                                    if (strD != null) {
                                        dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                    }
                                    Thread.currentThread().getName();
                                    if (!dVar.f7399d) {
                                        str = null;
                                        r12 = cVar6;
                                        if (!dVar.f7399d) {
                                        }
                                        arrayList = new ArrayList(dVar.f7403h.c());
                                        if (str == null) {
                                            arrayList.size();
                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                            if (mediaLibraryD0 != null) {
                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                            }
                                            Mh.g gVarR111111111112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                            this.f7436a = r12;
                                            this.f7437b = arrayList;
                                            this.f7438c = 6;
                                            obj = P0.a(gVarR111111111112, this);
                                            if (obj != aVar) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = cVar8;
                                                String str1111111111111114 = dVar.f7402g;
                                                Thread.currentThread().getName();
                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                    sVMediaError = r12.f37816a;
                                                    if (sVMediaError != null) {
                                                        aVarCode = sVMediaError.code();
                                                    } else {
                                                        aVarCode = null;
                                                    }
                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<J9.a.c> atomicReference111111111117 = dVar.w;
                                                    if (z10) {
                                                        cVar2 = J9.a.c.SAVED;
                                                    } else {
                                                        cVar2 = J9.a.c.IDLE;
                                                    }
                                                    atomicReference111111111117.set(cVar2);
                                                }
                                                Unit unit111111111116 = Unit.f62964a;
                                                r11 = r12;
                                            }
                                            break;
                                        } else {
                                            d.O(dVar, arrayList);
                                            if (dVar.T()) {
                                                dVar.f7407m.get().setSocialProfileID(str);
                                            }
                                            arrayList.size();
                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                            if (mediaLibraryD0 != null) {
                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                            }
                                            Mh.g gVarR111111111113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                            this.f7436a = r12;
                                            this.f7437b = arrayList;
                                            this.f7438c = 6;
                                            obj = P0.a(gVarR111111111113, this);
                                            if (obj != aVar) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = cVar8;
                                                String str1111111111111115 = dVar.f7402g;
                                                Thread.currentThread().getName();
                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                    sVMediaError = r12.f37816a;
                                                    if (sVMediaError != null) {
                                                        aVarCode = sVMediaError.code();
                                                    } else {
                                                        aVarCode = null;
                                                    }
                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<J9.a.c> atomicReference111111111118 = dVar.w;
                                                    if (z10) {
                                                        cVar2 = J9.a.c.SAVED;
                                                    } else {
                                                        cVar2 = J9.a.c.IDLE;
                                                    }
                                                    atomicReference111111111118.set(cVar2);
                                                }
                                                Unit unit111111111117 = Unit.f62964a;
                                                r11 = r12;
                                            }
                                            break;
                                            break;
                                        }
                                        String str21116 = dVar.f7402g;
                                        SVMediaError sVMediaError119 = r11.f37816a;
                                        Objects.toString(sVMediaError119 != null ? sVMediaError119.code() : null);
                                        return r11;
                                    }
                                    this.f7436a = cVar6;
                                    this.f7438c = 5;
                                    obj = d.N(dVar, this);
                                    cVar7 = cVar6;
                                    if (obj != aVar) {
                                        str = (String) obj;
                                        r12 = cVar7;
                                        if (!dVar.f7399d) {
                                        }
                                        arrayList = new ArrayList(dVar.f7403h.c());
                                        if (str == null) {
                                            arrayList.size();
                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                            if (mediaLibraryD0 != null) {
                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                            }
                                            Mh.g gVarR111111111114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                            this.f7436a = r12;
                                            this.f7437b = arrayList;
                                            this.f7438c = 6;
                                            obj = P0.a(gVarR111111111114, this);
                                            if (obj != aVar) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = cVar8;
                                                String str1111111111111116 = dVar.f7402g;
                                                Thread.currentThread().getName();
                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                    sVMediaError = r12.f37816a;
                                                    if (sVMediaError != null) {
                                                        aVarCode = sVMediaError.code();
                                                    } else {
                                                        aVarCode = null;
                                                    }
                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<J9.a.c> atomicReference111111111119 = dVar.w;
                                                    if (z10) {
                                                        cVar2 = J9.a.c.SAVED;
                                                    } else {
                                                        cVar2 = J9.a.c.IDLE;
                                                    }
                                                    atomicReference111111111119.set(cVar2);
                                                }
                                                Unit unit111111111118 = Unit.f62964a;
                                                r11 = r12;
                                            }
                                            break;
                                        } else {
                                            d.O(dVar, arrayList);
                                            if (dVar.T()) {
                                                dVar.f7407m.get().setSocialProfileID(str);
                                            }
                                            arrayList.size();
                                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                            if (mediaLibraryD0 != null) {
                                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                            }
                                            Mh.g gVarR111111111115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                            this.f7436a = r12;
                                            this.f7437b = arrayList;
                                            this.f7438c = 6;
                                            obj = P0.a(gVarR111111111115, this);
                                            if (obj != aVar) {
                                                r10 = r12;
                                                arrayList2 = arrayList;
                                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                                r12 = cVar8;
                                                String str1111111111111117 = dVar.f7402g;
                                                Thread.currentThread().getName();
                                                if (dVar.w.get() == J9.a.c.SAVING) {
                                                    sVMediaError = r12.f37816a;
                                                    if (sVMediaError != null) {
                                                        aVarCode = sVMediaError.code();
                                                    } else {
                                                        aVarCode = null;
                                                    }
                                                    if (aVarCode != SVMediaError.a.NoError) {
                                                        z10 = false;
                                                    }
                                                    AtomicReference<J9.a.c> atomicReference1111111111110 = dVar.w;
                                                    if (z10) {
                                                        cVar2 = J9.a.c.SAVED;
                                                    } else {
                                                        cVar2 = J9.a.c.IDLE;
                                                    }
                                                    atomicReference1111111111110.set(cVar2);
                                                }
                                                Unit unit111111111119 = Unit.f62964a;
                                                r11 = r12;
                                            }
                                            break;
                                            break;
                                        }
                                        String str21117 = dVar.f7402g;
                                        SVMediaError sVMediaError1110 = r11.f37816a;
                                        Objects.toString(sVMediaError1110 != null ? sVMediaError1110.code() : null);
                                        return r11;
                                    }
                                }
                            } else {
                                String str1111111111111118 = dVar.f7402g;
                                H.g(dVar.f7396a);
                                C1727u0.m(dVar.f7406k);
                                C1727u0.m(dVar.l);
                                C1727u0.m(dVar.f7405j);
                                strD = dVar.d();
                                if (strD != null) {
                                    dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                                }
                                Thread.currentThread().getName();
                                if (!dVar.f7399d) {
                                    str = null;
                                    r12 = cVar6;
                                    if (!dVar.f7399d) {
                                    }
                                    arrayList = new ArrayList(dVar.f7403h.c());
                                    if (str == null) {
                                        arrayList.size();
                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                        if (mediaLibraryD0 != null) {
                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                        }
                                        Mh.g gVarR111111111116 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                        this.f7436a = r12;
                                        this.f7437b = arrayList;
                                        this.f7438c = 6;
                                        obj = P0.a(gVarR111111111116, this);
                                        if (obj != aVar) {
                                            r10 = r12;
                                            arrayList2 = arrayList;
                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                            r12 = cVar8;
                                            String str1111111111111119 = dVar.f7402g;
                                            Thread.currentThread().getName();
                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                sVMediaError = r12.f37816a;
                                                if (sVMediaError != null) {
                                                    aVarCode = sVMediaError.code();
                                                } else {
                                                    aVarCode = null;
                                                }
                                                if (aVarCode != SVMediaError.a.NoError) {
                                                    z10 = false;
                                                }
                                                AtomicReference<J9.a.c> atomicReference1111111111111 = dVar.w;
                                                if (z10) {
                                                    cVar2 = J9.a.c.SAVED;
                                                } else {
                                                    cVar2 = J9.a.c.IDLE;
                                                }
                                                atomicReference1111111111111.set(cVar2);
                                            }
                                            Unit unit1111111111110 = Unit.f62964a;
                                            r11 = r12;
                                        }
                                        break;
                                    } else {
                                        d.O(dVar, arrayList);
                                        if (dVar.T()) {
                                            dVar.f7407m.get().setSocialProfileID(str);
                                        }
                                        arrayList.size();
                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                        if (mediaLibraryD0 != null) {
                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                        }
                                        Mh.g gVarR111111111117 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                        this.f7436a = r12;
                                        this.f7437b = arrayList;
                                        this.f7438c = 6;
                                        obj = P0.a(gVarR111111111117, this);
                                        if (obj != aVar) {
                                            r10 = r12;
                                            arrayList2 = arrayList;
                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                            r12 = cVar8;
                                            String str11111111111111110 = dVar.f7402g;
                                            Thread.currentThread().getName();
                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                sVMediaError = r12.f37816a;
                                                if (sVMediaError != null) {
                                                    aVarCode = sVMediaError.code();
                                                } else {
                                                    aVarCode = null;
                                                }
                                                if (aVarCode != SVMediaError.a.NoError) {
                                                    z10 = false;
                                                }
                                                AtomicReference<J9.a.c> atomicReference1111111111112 = dVar.w;
                                                if (z10) {
                                                    cVar2 = J9.a.c.SAVED;
                                                } else {
                                                    cVar2 = J9.a.c.IDLE;
                                                }
                                                atomicReference1111111111112.set(cVar2);
                                            }
                                            Unit unit1111111111111 = Unit.f62964a;
                                            r11 = r12;
                                        }
                                        break;
                                        break;
                                    }
                                    String str21118 = dVar.f7402g;
                                    SVMediaError sVMediaError1111 = r11.f37816a;
                                    Objects.toString(sVMediaError1111 != null ? sVMediaError1111.code() : null);
                                    return r11;
                                }
                                this.f7436a = cVar6;
                                this.f7438c = 5;
                                obj = d.N(dVar, this);
                                cVar7 = cVar6;
                                if (obj != aVar) {
                                    str = (String) obj;
                                    r12 = cVar7;
                                    if (!dVar.f7399d) {
                                    }
                                    arrayList = new ArrayList(dVar.f7403h.c());
                                    if (str == null) {
                                        arrayList.size();
                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                        if (mediaLibraryD0 != null) {
                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                        }
                                        Mh.g gVarR111111111118 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                        this.f7436a = r12;
                                        this.f7437b = arrayList;
                                        this.f7438c = 6;
                                        obj = P0.a(gVarR111111111118, this);
                                        if (obj != aVar) {
                                            r10 = r12;
                                            arrayList2 = arrayList;
                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                            r12 = cVar8;
                                            String str11111111111111111 = dVar.f7402g;
                                            Thread.currentThread().getName();
                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                sVMediaError = r12.f37816a;
                                                if (sVMediaError != null) {
                                                    aVarCode = sVMediaError.code();
                                                } else {
                                                    aVarCode = null;
                                                }
                                                if (aVarCode != SVMediaError.a.NoError) {
                                                    z10 = false;
                                                }
                                                AtomicReference<J9.a.c> atomicReference1111111111113 = dVar.w;
                                                if (z10) {
                                                    cVar2 = J9.a.c.SAVED;
                                                } else {
                                                    cVar2 = J9.a.c.IDLE;
                                                }
                                                atomicReference1111111111113.set(cVar2);
                                            }
                                            Unit unit1111111111112 = Unit.f62964a;
                                            r11 = r12;
                                        }
                                        break;
                                    } else {
                                        d.O(dVar, arrayList);
                                        if (dVar.T()) {
                                            dVar.f7407m.get().setSocialProfileID(str);
                                        }
                                        arrayList.size();
                                        mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                        if (mediaLibraryD0 != null) {
                                            throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                        }
                                        Mh.g gVarR111111111119 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                        this.f7436a = r12;
                                        this.f7437b = arrayList;
                                        this.f7438c = 6;
                                        obj = P0.a(gVarR111111111119, this);
                                        if (obj != aVar) {
                                            r10 = r12;
                                            arrayList2 = arrayList;
                                            cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                            K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                            r12 = cVar8;
                                            String str11111111111111112 = dVar.f7402g;
                                            Thread.currentThread().getName();
                                            if (dVar.w.get() == J9.a.c.SAVING) {
                                                sVMediaError = r12.f37816a;
                                                if (sVMediaError != null) {
                                                    aVarCode = sVMediaError.code();
                                                } else {
                                                    aVarCode = null;
                                                }
                                                if (aVarCode != SVMediaError.a.NoError) {
                                                    z10 = false;
                                                }
                                                AtomicReference<J9.a.c> atomicReference1111111111114 = dVar.w;
                                                if (z10) {
                                                    cVar2 = J9.a.c.SAVED;
                                                } else {
                                                    cVar2 = J9.a.c.IDLE;
                                                }
                                                atomicReference1111111111114.set(cVar2);
                                            }
                                            Unit unit1111111111113 = Unit.f62964a;
                                            r11 = r12;
                                        }
                                        break;
                                        break;
                                    }
                                    String str21119 = dVar.f7402g;
                                    SVMediaError sVMediaError1112 = r11.f37816a;
                                    Objects.toString(sVMediaError1112 != null ? sVMediaError1112.code() : null);
                                    return r11;
                                }
                            }
                            return aVar;
                        case 4:
                            com.apple.android.medialibrary.results.c cVar14 = this.f7436a;
                            p020ai.r.b(obj);
                            cVar6 = cVar14;
                            String str11111111111111113 = dVar.f7402g;
                            H.g(dVar.f7396a);
                            C1727u0.m(dVar.f7406k);
                            C1727u0.m(dVar.l);
                            C1727u0.m(dVar.f7405j);
                            strD = dVar.d();
                            if (strD != null) {
                                dVar.setPlaylistProperty(J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID, strD);
                            }
                            Thread.currentThread().getName();
                            if (!dVar.f7399d) {
                                str = null;
                                r12 = cVar6;
                                if (!dVar.f7399d) {
                                }
                                arrayList = new ArrayList(dVar.f7403h.c());
                                if (str == null) {
                                    arrayList.size();
                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                    if (mediaLibraryD0 != null) {
                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                    }
                                    Mh.g gVarR1111111111110 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                    this.f7436a = r12;
                                    this.f7437b = arrayList;
                                    this.f7438c = 6;
                                    obj = P0.a(gVarR1111111111110, this);
                                    if (obj != aVar) {
                                        r10 = r12;
                                        arrayList2 = arrayList;
                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                        r12 = cVar8;
                                        String str11111111111111114 = dVar.f7402g;
                                        Thread.currentThread().getName();
                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                            sVMediaError = r12.f37816a;
                                            if (sVMediaError != null) {
                                                aVarCode = sVMediaError.code();
                                            } else {
                                                aVarCode = null;
                                            }
                                            if (aVarCode != SVMediaError.a.NoError) {
                                                z10 = false;
                                            }
                                            AtomicReference<J9.a.c> atomicReference1111111111115 = dVar.w;
                                            if (z10) {
                                                cVar2 = J9.a.c.SAVED;
                                            } else {
                                                cVar2 = J9.a.c.IDLE;
                                            }
                                            atomicReference1111111111115.set(cVar2);
                                        }
                                        Unit unit1111111111114 = Unit.f62964a;
                                        r11 = r12;
                                    }
                                    break;
                                } else {
                                    d.O(dVar, arrayList);
                                    if (dVar.T()) {
                                        dVar.f7407m.get().setSocialProfileID(str);
                                    }
                                    arrayList.size();
                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                    if (mediaLibraryD0 != null) {
                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                    }
                                    Mh.g gVarR1111111111111 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                    this.f7436a = r12;
                                    this.f7437b = arrayList;
                                    this.f7438c = 6;
                                    obj = P0.a(gVarR1111111111111, this);
                                    if (obj != aVar) {
                                        r10 = r12;
                                        arrayList2 = arrayList;
                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                        r12 = cVar8;
                                        String str11111111111111115 = dVar.f7402g;
                                        Thread.currentThread().getName();
                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                            sVMediaError = r12.f37816a;
                                            if (sVMediaError != null) {
                                                aVarCode = sVMediaError.code();
                                            } else {
                                                aVarCode = null;
                                            }
                                            if (aVarCode != SVMediaError.a.NoError) {
                                                z10 = false;
                                            }
                                            AtomicReference<J9.a.c> atomicReference1111111111116 = dVar.w;
                                            if (z10) {
                                                cVar2 = J9.a.c.SAVED;
                                            } else {
                                                cVar2 = J9.a.c.IDLE;
                                            }
                                            atomicReference1111111111116.set(cVar2);
                                        }
                                        Unit unit1111111111115 = Unit.f62964a;
                                        r11 = r12;
                                    }
                                    break;
                                    break;
                                }
                                String str211110 = dVar.f7402g;
                                SVMediaError sVMediaError1113 = r11.f37816a;
                                Objects.toString(sVMediaError1113 != null ? sVMediaError1113.code() : null);
                                return r11;
                            }
                            this.f7436a = cVar6;
                            this.f7438c = 5;
                            obj = d.N(dVar, this);
                            cVar7 = cVar6;
                            if (obj != aVar) {
                                str = (String) obj;
                                r12 = cVar7;
                                if (!dVar.f7399d) {
                                }
                                arrayList = new ArrayList(dVar.f7403h.c());
                                if (str == null) {
                                    arrayList.size();
                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                    if (mediaLibraryD0 != null) {
                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                    }
                                    Mh.g gVarR1111111111112 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                    this.f7436a = r12;
                                    this.f7437b = arrayList;
                                    this.f7438c = 6;
                                    obj = P0.a(gVarR1111111111112, this);
                                    if (obj != aVar) {
                                        r10 = r12;
                                        arrayList2 = arrayList;
                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                        r12 = cVar8;
                                        String str11111111111111116 = dVar.f7402g;
                                        Thread.currentThread().getName();
                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                            sVMediaError = r12.f37816a;
                                            if (sVMediaError != null) {
                                                aVarCode = sVMediaError.code();
                                            } else {
                                                aVarCode = null;
                                            }
                                            if (aVarCode != SVMediaError.a.NoError) {
                                                z10 = false;
                                            }
                                            AtomicReference<J9.a.c> atomicReference1111111111117 = dVar.w;
                                            if (z10) {
                                                cVar2 = J9.a.c.SAVED;
                                            } else {
                                                cVar2 = J9.a.c.IDLE;
                                            }
                                            atomicReference1111111111117.set(cVar2);
                                        }
                                        Unit unit1111111111116 = Unit.f62964a;
                                        r11 = r12;
                                    }
                                    break;
                                } else {
                                    d.O(dVar, arrayList);
                                    if (dVar.T()) {
                                        dVar.f7407m.get().setSocialProfileID(str);
                                    }
                                    arrayList.size();
                                    mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                    if (mediaLibraryD0 != null) {
                                        throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                    }
                                    Mh.g gVarR1111111111113 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                    this.f7436a = r12;
                                    this.f7437b = arrayList;
                                    this.f7438c = 6;
                                    obj = P0.a(gVarR1111111111113, this);
                                    if (obj != aVar) {
                                        r10 = r12;
                                        arrayList2 = arrayList;
                                        cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                        K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                        r12 = cVar8;
                                        String str11111111111111117 = dVar.f7402g;
                                        Thread.currentThread().getName();
                                        if (dVar.w.get() == J9.a.c.SAVING) {
                                            sVMediaError = r12.f37816a;
                                            if (sVMediaError != null) {
                                                aVarCode = sVMediaError.code();
                                            } else {
                                                aVarCode = null;
                                            }
                                            if (aVarCode != SVMediaError.a.NoError) {
                                                z10 = false;
                                            }
                                            AtomicReference<J9.a.c> atomicReference1111111111118 = dVar.w;
                                            if (z10) {
                                                cVar2 = J9.a.c.SAVED;
                                            } else {
                                                cVar2 = J9.a.c.IDLE;
                                            }
                                            atomicReference1111111111118.set(cVar2);
                                        }
                                        Unit unit1111111111117 = Unit.f62964a;
                                        r11 = r12;
                                    }
                                    break;
                                    break;
                                }
                                String str211111 = dVar.f7402g;
                                SVMediaError sVMediaError1114 = r11.f37816a;
                                Objects.toString(sVMediaError1114 != null ? sVMediaError1114.code() : null);
                                return r11;
                            }
                            return aVar;
                        case 5:
                            com.apple.android.medialibrary.results.c cVar15 = this.f7436a;
                            p020ai.r.b(obj);
                            cVar7 = cVar15;
                            str = (String) obj;
                            r12 = cVar7;
                            if (!dVar.f7399d) {
                            }
                            arrayList = new ArrayList(dVar.f7403h.c());
                            if (str == null) {
                                arrayList.size();
                                mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                                if (mediaLibraryD0 != null) {
                                    throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                                }
                                Mh.g gVarR1111111111114 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                                this.f7436a = r12;
                                this.f7437b = arrayList;
                                this.f7438c = 6;
                                obj = P0.a(gVarR1111111111114, this);
                                if (obj != aVar) {
                                    r10 = r12;
                                    arrayList2 = arrayList;
                                    cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                    K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                    r12 = cVar8;
                                    String str11111111111111118 = dVar.f7402g;
                                    Thread.currentThread().getName();
                                    if (dVar.w.get() == J9.a.c.SAVING) {
                                        sVMediaError = r12.f37816a;
                                        if (sVMediaError != null) {
                                            aVarCode = sVMediaError.code();
                                        } else {
                                            aVarCode = null;
                                        }
                                        if (aVarCode != SVMediaError.a.NoError) {
                                            z10 = false;
                                        }
                                        AtomicReference<J9.a.c> atomicReference1111111111119 = dVar.w;
                                        if (z10) {
                                            cVar2 = J9.a.c.SAVED;
                                        } else {
                                            cVar2 = J9.a.c.IDLE;
                                        }
                                        atomicReference1111111111119.set(cVar2);
                                    }
                                    Unit unit1111111111118 = Unit.f62964a;
                                    r11 = r12;
                                    break;
                                }
                                return aVar;
                            }
                            d.O(dVar, arrayList);
                            if (dVar.T()) {
                                dVar.f7407m.get().setSocialProfileID(str);
                                break;
                            }
                            arrayList.size();
                            mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                            if (mediaLibraryD0 != null) {
                                throw new IllegalStateException((dVar.f7402g + " : save: MediaLibrary is null").toString());
                            }
                            Mh.g gVarR1111111111115 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r0(dVar.f7407m, arrayList);
                            this.f7436a = r12;
                            this.f7437b = arrayList;
                            this.f7438c = 6;
                            obj = P0.a(gVarR1111111111115, this);
                            if (obj != aVar) {
                                r10 = r12;
                                arrayList2 = arrayList;
                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                r12 = cVar8;
                                String str11111111111111119 = dVar.f7402g;
                                Thread.currentThread().getName();
                                if (dVar.w.get() == J9.a.c.SAVING) {
                                    sVMediaError = r12.f37816a;
                                    if (sVMediaError != null) {
                                        aVarCode = sVMediaError.code();
                                    } else {
                                        aVarCode = null;
                                    }
                                    if (aVarCode != SVMediaError.a.NoError) {
                                        z10 = false;
                                    }
                                    AtomicReference<J9.a.c> atomicReference11111111111110 = dVar.w;
                                    if (z10) {
                                        cVar2 = J9.a.c.SAVED;
                                    } else {
                                        cVar2 = J9.a.c.IDLE;
                                    }
                                    atomicReference11111111111110.set(cVar2);
                                }
                                Unit unit1111111111119 = Unit.f62964a;
                                r11 = r12;
                                break;
                            }
                            return aVar;
                            String str211112 = dVar.f7402g;
                            SVMediaError sVMediaError1115 = r11.f37816a;
                            Objects.toString(sVMediaError1115 != null ? sVMediaError1115.code() : null);
                            return r11;
                        case 6:
                            arrayList2 = this.f7437b;
                            r10 = this.f7436a;
                            try {
                                p020ai.r.b(obj);
                                r10 = r10;
                                cVar8 = (com.apple.android.medialibrary.results.c) obj;
                                K.c(Log.d(dVar.f7402g, "save() Save current thread " + Thread.currentThread().getName() + " number of persistent ids to save " + arrayList2.size()));
                                r12 = cVar8;
                            } catch (Exception e14) {
                                e = e14;
                                dVar.w.set(J9.a.c.IDLE);
                                e.toString();
                                d.U("exception while saving playlist " + e);
                                cVar = r10;
                                r12 = cVar;
                                String str111111111111111110 = dVar.f7402g;
                                Thread.currentThread().getName();
                                if (dVar.w.get() == J9.a.c.SAVING) {
                                    sVMediaError = r12.f37816a;
                                    if (sVMediaError != null) {
                                        aVarCode = sVMediaError.code();
                                    } else {
                                        aVarCode = null;
                                    }
                                    if (aVarCode != SVMediaError.a.NoError) {
                                        z10 = false;
                                    }
                                    AtomicReference<J9.a.c> atomicReference11111111111111 = dVar.w;
                                    if (z10) {
                                        cVar2 = J9.a.c.SAVED;
                                    } else {
                                        cVar2 = J9.a.c.IDLE;
                                    }
                                    atomicReference11111111111111.set(cVar2);
                                }
                                Unit unit11111111111110 = Unit.f62964a;
                                r11 = r12;
                                String str211113 = dVar.f7402g;
                                SVMediaError sVMediaError1116 = r11.f37816a;
                                Objects.toString(sVMediaError1116 != null ? sVMediaError1116.code() : null);
                                return r11;
                            }
                            String str111111111111111111 = dVar.f7402g;
                            Thread.currentThread().getName();
                            if (dVar.w.get() == J9.a.c.SAVING) {
                                sVMediaError = r12.f37816a;
                                if (sVMediaError != null) {
                                    aVarCode = sVMediaError.code();
                                } else {
                                    aVarCode = null;
                                }
                                if (aVarCode != SVMediaError.a.NoError) {
                                    z10 = false;
                                }
                                AtomicReference<J9.a.c> atomicReference11111111111112 = dVar.w;
                                if (z10) {
                                    cVar2 = J9.a.c.SAVED;
                                } else {
                                    cVar2 = J9.a.c.IDLE;
                                }
                                atomicReference11111111111112.set(cVar2);
                            }
                            Unit unit11111111111111 = Unit.f62964a;
                            r11 = r12;
                            String str211114 = dVar.f7402g;
                            SVMediaError sVMediaError1117 = r11.f37816a;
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
                K.c(Log.e(dVar.f7402g, "exception in with context while saving playlist " + e));
                r11 = r12;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$1", f = "MediaApiPlaylistSessionImpl.kt", l = {404}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i f7441b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(i iVar, Continuation continuation) {
            super(2, continuation);
            this.f7441b = iVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f7441b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f7440a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Boolean bool = Boolean.TRUE;
                this.f7440a = 1;
                if (this.f7441b.invoke(bool, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$2", f = "MediaApiPlaylistSessionImpl.kt", l = {BR.stationSubTitle}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f7442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7443b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaApiResponse f7445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ i f7446e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(MediaApiResponse mediaApiResponse, i iVar, Continuation continuation) {
            super(2, continuation);
            this.f7445d = mediaApiResponse;
            this.f7446e = iVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new h(this.f7445d, this.f7446e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            d dVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f7443b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                d dVar2 = d.this;
                C2505d c2505d = dVar2.f7409o;
                this.f7442a = dVar2;
                this.f7443b = 1;
                Object objLoadAll = this.f7445d.loadAll(c2505d, this.f7446e, this);
                if (objLoadAll == aVar) {
                    return aVar;
                }
                obj = objLoadAll;
                dVar = dVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = this.f7442a;
                p020ai.r.b(obj);
            }
            dVar.f7415u = (InterfaceC1721r0) obj;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$callback$1", f = "MediaApiPlaylistSessionImpl.kt", l = {1741}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public K9.h f7447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f7448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7449c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ MediaApiResponse f7451e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f7452f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f7453g;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$callback$1$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d f7454a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ArrayList<MediaEntity> f7455b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar, ArrayList<MediaEntity> arrayList, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f7454a = dVar;
                this.f7455b = arrayList;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f7454a, this.f7455b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                d.M(this.f7454a, this.f7455b);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements OnDuplicatesDialogEvent.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d f7456a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1709l f7457b;

            public b(d dVar, C1709l c1709l) {
                this.f7456a = dVar;
                this.f7457b = c1709l;
            }

            @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a
            public final void a(boolean z10) {
                String str = this.f7456a.f7402g;
                Thread.currentThread().getName();
                this.f7457b.resumeWith(Boolean.valueOf(z10));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(MediaApiResponse mediaApiResponse, MediaEntity mediaEntity, boolean z10, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f7451e = mediaApiResponse;
            this.f7452f = mediaEntity;
            this.f7453g = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new i(this.f7451e, this.f7452f, this.f7453g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return ((i) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            K9.h hVar;
            List<String> list;
            MediaEntity mediaEntity;
            Map<String, Relationship> relationships;
            Relationship relationship;
            MediaEntity[] entities;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f7449c;
            MediaEntity mediaEntity2 = this.f7452f;
            boolean z10 = this.f7453g;
            d dVar = d.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                String str = dVar.f7402g;
                Thread.currentThread().getName();
                MediaApiResponse mediaApiResponse = this.f7451e;
                MediaEntity[] data = mediaApiResponse.getData();
                if (data != null && (mediaEntity = data[0]) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get("tracks")) != null && (entities = relationship.getEntities()) != null) {
                    new Integer(entities.length);
                }
                K9.f fVar = K9.f.f10716a;
                Ee.f fVar2 = dVar.f7401f;
                boolean z11 = dVar.f7399d;
                fVar.getClass();
                K9.h hVarB = K9.f.b(mediaApiResponse, fVar2, z11);
                ArrayList arrayListA = hVarB.a();
                ArrayList<MediaEntity> arrayList = hVarB.f10726e;
                arrayList.size();
                if (!arrayList.isEmpty()) {
                    dVar.f7413s = C1699g.c(dVar.f7409o, dVar.f7406k, null, new a(dVar, arrayList, null), 2);
                }
                Pair pairS = dVar.S(arrayListA);
                List<String> list2 = (List) pairS.getSecond();
                int size = ((List) pairS.getFirst()).size();
                if (size > 0) {
                    if (dVar.D(mediaEntity2)) {
                        Objects.toString(mediaEntity2);
                    }
                    Thread.currentThread().getName();
                    this.f7447a = hVarB;
                    this.f7448b = list2;
                    this.f7449c = 1;
                    C1709l c1709l = new C1709l(1, W.c(this));
                    c1709l.s();
                    dVar.f7400e.postValue(new OnDuplicatesDialogEvent(list2.size(), size, new b(dVar, c1709l)));
                    Object objR = c1709l.r();
                    if (objR == aVar) {
                        return aVar;
                    }
                    obj = objR;
                    hVar = hVarB;
                    list = list2;
                } else {
                    Thread.currentThread().getName();
                    dVar.f7404i.d(hVarB, null);
                    dVar.Y(z10);
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = this.f7448b;
            hVar = this.f7447a;
            p020ai.r.b(obj);
            if (((Boolean) obj).booleanValue()) {
                dVar.f7404i.d(hVar, null);
            } else {
                dVar.f7404i.d(hVar, list);
            }
            String str2 = dVar.f7402g;
            dVar.D(mediaEntity2);
            dVar.Y(z10);
            return Unit.f62964a;
        }
    }

    public d() {
        throw null;
    }

    public d(J9.a.b sessionType, G scope, MediaApiResponse mediaApiResponse, long j10, MediaEntity mediaEntity, ArrayList arrayList, MediaLibrary mediaLibrary, int i10) throws Exception {
        MediaEntity[] data;
        mediaApiResponse = (i10 & 4) != 0 ? null : mediaApiResponse;
        j10 = (i10 & 8) != 0 ? 0L : j10;
        mediaEntity = (i10 & 16) != 0 ? null : mediaEntity;
        arrayList = (i10 & 32) != 0 ? new ArrayList() : arrayList;
        kotlin.jvm.internal.l.g(sessionType, "sessionType");
        kotlin.jvm.internal.l.g(scope, "scope");
        this.f7396a = scope;
        this.f7397b = j10;
        MutableLiveData<com.apple.android.medialibrary.playlist.events.f> mutableLiveData = new MutableLiveData<>();
        this.f7400e = mutableLiveData;
        Ee.f fVar = new Ee.f(mutableLiveData);
        this.f7401f = fVar;
        this.f7402g = J9.a.class.getSimpleName();
        this.f7404i = new K9.j(fVar);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f7405j = new C1706j0(executorServiceNewSingleThreadExecutor);
        Xj.c cVar = Y.f13596a;
        Xj.b bVar = Xj.b.f26480b;
        this.f7406k = bVar;
        ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.l.f(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(...)");
        this.l = new C1706j0(executorServiceNewSingleThreadExecutor2);
        this.f7408n = new AtomicBoolean(false);
        C2505d c2505dA = H.a(ei.e.a.C0675a.c(Gj.p.c(), bVar).plus(new x(this)));
        this.f7409o = c2505dA;
        Pj.c cVarA = Pj.k.a(com.google.android.exoplayer2.util.Log.LOG_LEVEL_OFF, 6, null);
        C1699g.c(scope, null, null, new o(cVarA, null), 3);
        this.f7410p = cVarA;
        this.w = new AtomicReference<>(J9.a.c.IDLE);
        this.f7395B = 60;
        J9.a.EnumC0078a enumC0078a = J9.a.EnumC0078a.START;
        System.currentTimeMillis();
        if (mediaLibrary == null) {
            throw new IllegalStateException("MediaApiPlaylistSessionImpl: MediaLibrary is null");
        }
        int i11 = a.f7420a[sessionType.ordinal()];
        if (i11 == 1) {
            this.f7403h = new y(null, 3);
            this.f7407m = SVPlaylistSessionNative.SVPlaylistCreateSession.create(mediaLibrary.n(), j10, true);
            if (mediaEntity != null) {
                C1699g.c(c2505dA, null, null, new I9.b(this, mediaEntity, null), 3);
            }
            if (!arrayList.isEmpty()) {
                C1699g.c(c2505dA, null, null, new I9.c(this, arrayList, null), 3);
            }
        } else {
            if (i11 != 2) {
                throw new p020ai.n();
            }
            this.f7403h = new y(mediaApiResponse, 2);
            MediaEntity mediaEntity2 = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
            if (mediaEntity2 == null || !(mediaEntity2 instanceof Playlist)) {
                throw new Exception("Init existing playlist, mediaApiResponse has no playlist inside the response");
            }
            Playlist playlist = (Playlist) mediaEntity2;
            LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            this.f7398c = playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsSmart() : false;
            LibraryAttributes libraryAttributes2 = playlist.getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
            this.f7399d = playlistLibraryAttributes2 != null ? playlistLibraryAttributes2.getIsCollaborative() : false;
            LibraryAttributes libraryAttributes3 = playlist.getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes3 = libraryAttributes3 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes3 : null;
            boolean zIsSharedPlaylist = playlistLibraryAttributes3 != null ? playlistLibraryAttributes3.getIsSharedPlaylist() : false;
            SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRefCreate = SVPlaylistSessionNative.SVPlaylistEditSession.create(mediaLibrary.n(), j10);
            this.f7407m = sVPlaylistSessionSRefCreate;
            sVPlaylistSessionSRefCreate.get().init();
            makePlaylistVisible(zIsSharedPlaylist);
        }
        this.f7417x = new G9.g();
        System.currentTimeMillis();
        this.f7403h.g();
    }

    public static final void H(d dVar, G9.a aVar, String str) {
        dVar.getClass();
        try {
            p064ci.c cVarP = dVar.P(str, aVar);
            cVarP.toString();
            y yVar = dVar.f7403h;
            G9.e eVar = aVar.f5147c;
            if (eVar == null) {
                yVar.i(cVarP);
                return;
            }
            Map<String, MediaEntity> map = eVar.f5153b;
            p298o8.h<K9.g> hVar = eVar.f5152a;
            hVar.f67094b.size();
            map.size();
            yVar.b(hVar, cVarP);
            dVar.f7413s = C1699g.c(dVar.f7409o, dVar.f7406k, null, new I9.e(dVar, map, null), 2);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            e11.toString();
            K6.a aVar2 = K6.a.ANTHEM_QUERY;
            String message = e11.getMessage();
            if (message == null) {
                message = "";
            }
            Ee.f.b(dVar.f7401f, message, aVar2, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object I(d dVar, p150gi.c cVar) {
        I9.f fVar;
        dVar.getClass();
        if (cVar instanceof I9.f) {
            fVar = (I9.f) cVar;
            int i10 = fVar.f7463d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f7463d = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new I9.f(dVar, cVar);
            }
        } else {
            fVar = new I9.f(dVar, cVar);
        }
        Object obj = fVar.f7461b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f7463d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            System.currentTimeMillis();
            J0 j10 = dVar.f7411q;
            if (j10 != null) {
                fVar.f7460a = dVar;
                fVar.f7463d = 1;
                if (j10.L(fVar) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = fVar.f7460a;
            p020ai.r.b(obj);
        }
        System.currentTimeMillis();
        String str = dVar.f7402g;
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public static final Object J(d dVar, K9.a aVar, String str, String str2, String str3, String str4, p150gi.c cVar) {
        I9.g gVar;
        Object obj;
        Object objPrevious;
        d dVar2 = dVar;
        dVar2.getClass();
        if (cVar instanceof I9.g) {
            gVar = (I9.g) cVar;
            int i10 = gVar.f7467d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f7467d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new I9.g(dVar2, cVar);
            }
        } else {
            gVar = new I9.g(dVar2, cVar);
        }
        I9.g gVar2 = gVar;
        Object objC = gVar2.f7465b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar2.f7467d;
        try {
            if (i11 == 0) {
                p020ai.r.b(objC);
                y yVar = dVar2.f7403h;
                List<K9.g> listB = yVar.f7547a.f10723b.b();
                List<p298o8.h<K9.g>> revisions = yVar.f7547a.f10723b.a(null);
                G9.g gVar3 = dVar2.f7417x;
                gVar3.getClass();
                kotlin.jvm.internal.l.g(revisions, "revisions");
                Iterator it = p042bi.s.F(revisions).iterator();
                do {
                    ListIterator<T> listIterator = ((J.a) it).f36218a;
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!gVar3.f5159b.containsKey(((p298o8.h) objPrevious).f67093a));
                p298o8.h hVar = (p298o8.h) objPrevious;
                List<p298o8.h<K9.g>> listA = yVar.f7547a.f10723b.a(hVar != null ? hVar.f67093a : null);
                listB.size();
                listA.size();
                long jU = C1149a.u(dVar2.f7395B, Hj.c.SECONDS);
                obj = null;
                try {
                    I9.h hVar2 = new I9.h(dVar2, aVar, str, str2, str3, str4, listB, hVar, listA, null);
                    gVar2.f7464a = dVar2;
                    gVar2.f7467d = 1;
                    objC = S0.c(jU, hVar2, gVar2);
                    if (objC == aVar2) {
                        return aVar2;
                    }
                } catch (Q0 unused) {
                    String str5 = dVar2.f7402g;
                    return obj;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar2 = gVar2.f7464a;
                p020ai.r.b(objC);
                obj = null;
            }
            return (G9.a) objC;
        } catch (Q0 unused2) {
            obj = null;
        }
    }

    public static final void K(d dVar, K9.a aVar, G9.b bVar) {
        K9.b bVar2;
        dVar.getClass();
        Objects.toString(aVar);
        Objects.toString(bVar);
        switch (a.f7421b[aVar.ordinal()]) {
            case 1:
                bVar2 = K9.b.INITIALIZE;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                bVar2 = K9.b.QUERY;
                break;
            default:
                throw new p020ai.n();
        }
        K6.a aVar2 = bVar.f5148a;
        String str = bVar.f5149b;
        if (str == null) {
            str = "";
        }
        Ee.f.b(dVar.f7401f, str, aVar2, 12);
        X(dVar, bVar2, null, null, 14);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object L(d dVar, MediaEntity mediaEntity, p150gi.c cVar) {
        k kVar;
        B b10;
        dVar.getClass();
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f7489e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f7489e = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(dVar, cVar);
            }
        } else {
            kVar = new k(dVar, cVar);
        }
        Object obj = kVar.f7487c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = kVar.f7489e;
        if (i11 == 0) {
            p020ai.r.b(obj);
            b10 = new B();
            InterfaceC1832g<MediaApiResponse> interfaceC1832gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(new MediaApiQueryCmd.Builder().forEntity(mediaEntity).withSources(L.q(new Integer(2))).withQueryResults(true).build());
            l lVar = new l(b10, 0);
            kVar.f7485a = dVar;
            kVar.f7486b = b10;
            kVar.f7489e = 1;
            if (interfaceC1832gQueryEntityWithFlow.collect(lVar, kVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            B b11 = kVar.f7486b;
            d dVar2 = kVar.f7485a;
            p020ai.r.b(obj);
            b10 = b11;
            dVar = dVar2;
        }
        String str = dVar.f7402g;
        return Boolean.valueOf(b10.f62965a);
    }

    public static final void M(d dVar, List list) {
        Long persistentId;
        if (!dVar.T()) {
            V("Import - importItems");
            return;
        }
        System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEntity mediaEntity = (MediaEntity) it.next();
            if (mediaEntity.getPersistentId() == null || ((persistentId = mediaEntity.getPersistentId()) != null && persistentId.longValue() == 0)) {
                LookupItem.LookupItemPtr lookupItemPtrA = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null));
                if (lookupItemPtrA != null) {
                    arrayList.add(lookupItemPtrA);
                }
            }
        }
        J0 j10 = dVar.f7413s;
        if (j10 == null || !j10.e0()) {
            arrayList.size();
            if (arrayList.isEmpty()) {
                return;
            }
            LookupItem.LookupItemPtr[] lookupItemPtrArr = (LookupItem.LookupItemPtr[]) arrayList.toArray(new LookupItem.LookupItemPtr[0]);
            LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector((LookupItem.LookupItemPtr[]) Arrays.copyOf(lookupItemPtrArr, lookupItemPtrArr.length));
            SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = dVar.f7407m;
            if (sVPlaylistSessionSRef.isNull() || sVPlaylistSessionSRef.get() == null) {
                return;
            }
            J0 j11 = dVar.f7413s;
            if (j11 == null || !j11.e0()) {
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
                            long jAt = stringIntUnorderedMapPtrImportItems.get().at(mediaEntity2.getId());
                            if (mediaEntity2.getId() != null) {
                                Long lValueOf = Long.valueOf(jAt);
                                String id2 = mediaEntity2.getId();
                                kotlin.jvm.internal.l.d(id2);
                                map.put(id2, lValueOf);
                            } else {
                                Ee.f.b(dVar.f7401f, "Import - importItems oid canot be null", null, 14);
                            }
                        } catch (Exception e10) {
                            U("Import - Exception while trying to get the persistentId of the item imported " + mediaEntity2.getId() + " " + e10);
                        }
                    }
                    y yVar = dVar.f7403h;
                    yVar.f7547a.f10725d.putAll(map);
                    map.size();
                    yVar.f7547a.f10725d.size();
                }
                System.currentTimeMillis();
                Thread.currentThread().getName();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object N(d dVar, p150gi.c cVar) {
        q qVar;
        p243lb.b bVarE;
        d dVar2;
        p243lb.b bVar;
        UserProfile userProfile;
        dVar.getClass();
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i10 = qVar.f7515e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f7515e = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(dVar, cVar);
            }
        } else {
            qVar = new q(dVar, cVar);
        }
        Object obj = qVar.f7513c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = qVar.f7515e;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                AppleMusicApplication.a.a();
                UserProfile userProfileC = Xa.c.c();
                String socialProfileId = userProfileC != null ? userProfileC.getSocialProfileId() : null;
                if (socialProfileId != null && !A.Q(socialProfileId)) {
                    return socialProfileId;
                }
                bVarE = D1.v.e();
                if (!bVarE.a().isLoggedIn()) {
                    return null;
                }
                try {
                    long jDsid = bVarE.a().dsid();
                    qVar.f7511a = dVar;
                    qVar.f7512b = bVarE;
                    qVar.f7515e = 1;
                    Object objA = p516zb.q.a(jDsid, qVar);
                    if (objA == aVar) {
                        return aVar;
                    }
                    dVar2 = dVar;
                    bVar = bVarE;
                    obj = objA;
                } catch (Exception e10) {
                    e = e10;
                    String str = dVar.f7402g;
                    e.toString();
                    bVar = bVarE;
                    userProfile = null;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = qVar.f7512b;
                dVar2 = qVar.f7511a;
                try {
                    p020ai.r.b(obj);
                } catch (Exception e11) {
                    bVarE = bVar;
                    dVar = dVar2;
                    e = e11;
                    String str2 = dVar.f7402g;
                    e.toString();
                    bVar = bVarE;
                    userProfile = null;
                }
            }
            userProfile = (UserProfile) obj;
            if (userProfile == null) {
                return null;
            }
            bVar.i().addProfile(userProfile);
            String socialProfileId2 = userProfile.getSocialProfileId();
            if (A.Q(socialProfileId2)) {
                return null;
            }
            return socialProfileId2;
        } catch (CancellationException e12) {
            throw e12;
        }
    }

    public static final void O(d dVar, ArrayList arrayList) {
        if (dVar.T()) {
            y yVar = dVar.f7403h;
            ArrayList arrayList2 = yVar.f7548b;
            Set setR0 = p042bi.v.R0(arrayList2);
            ArrayList arrayListC = yVar.c();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayListC) {
                if (!setR0.contains(Long.valueOf(((Number) obj).longValue()))) {
                    arrayList3.add(obj);
                }
            }
            boolean zIsEmpty = arrayList2.isEmpty();
            SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = dVar.f7407m;
            if (zIsEmpty) {
                if (arrayList3.isEmpty()) {
                    return;
                }
                sVPlaylistSessionSRef.get().setChangedPids(new Int64Vector.Int64VectorNative(p042bi.x.f36258a), new Int64Vector.Int64VectorNative(arrayList3));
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

    public static void Q(d dVar) throws Exception {
        if (dVar.f7398c) {
            throw new Exception("Import - SmartPlaylist cannot be edited");
        }
    }

    public static void U(String str) {
        if (str == null || FirebaseCrashlytics.getInstance() == null) {
            return;
        }
        FirebaseCrashlytics.getInstance().log(str);
    }

    public static void V(String str) {
        U("playlist session ref is invalid release " + str);
    }

    public static void X(d dVar, K9.b bVar, List list, String str, int i10) {
        int i11 = i10 & 2;
        p042bi.x xVar = p042bi.x.f36258a;
        List list2 = i11 != 0 ? xVar : list;
        String str2 = (i10 & 8) != 0 ? null : str;
        y yVar = dVar.f7403h;
        String strE = yVar.e("playlist_name_key");
        if (strE == null) {
            strE = "";
        }
        dVar.setPlaylistProperty(J6.f.a.PLAYLIST_NAME, strE);
        String strE2 = yVar.e("playlist_rationale_key");
        String str3 = strE2 == null ? "" : strE2;
        K6.b bVarR = dVar.R();
        list2.size();
        Thread.currentThread().getName();
        Objects.toString(bVar);
        Xj.c cVar = Y.f13596a;
        C1699g.c(dVar.f7396a, Uj.q.f22955a, null, new w(dVar, bVar, list2, xVar, str3, str2, bVarR, null), 2);
    }

    @Override // J9.a
    public final void A(MediaApiResponse mediaApiResponse) throws Exception {
        kotlin.jvm.internal.l.g(mediaApiResponse, "mediaApiResponse");
        W(mediaApiResponse, false);
    }

    @Override // J9.a
    public final boolean B() {
        return this.f7403h.f7547a.f10723b.c();
    }

    @Override // J9.a
    public final boolean C() {
        return this.f7399d;
    }

    @Override // J9.a
    public final boolean D(MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        String id2 = mediaEntity.getId();
        String universalCloudLibraryId = (id2 == null || id2.length() == 0) ? mediaEntity.getUniversalCloudLibraryId() : mediaEntity.getId();
        if (universalCloudLibraryId == null) {
            Ee.f.b(this.f7401f, "Id cannot be null in isContainerSelected", null, 14);
            return false;
        }
        K9.j jVar = this.f7404i;
        jVar.getClass();
        return jVar.f10734d.containsKey(universalCloudLibraryId);
    }

    @Override // J9.a
    public final void E(MediaEntity mediaEntity, MediaEntity mediaEntity2, int i10) throws Exception {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        Q(this);
        C1699g.c(this.f7409o, this.f7405j, null, new v(this, mediaEntity, mediaEntity2, false, i10, null), 2);
    }

    @Override // J9.a
    public final void F(String title) {
        kotlin.jvm.internal.l.g(title, "title");
        J6.f.a aVar = J6.f.a.PLAYLIST_NAME;
        if (title.equals(getPlaylistProperty(aVar))) {
            return;
        }
        try {
            y yVar = this.f7403h;
            p064ci.c cVar = new p064ci.c();
            cVar.put("playlist_name_key", title);
            yVar.i(cVar.b());
            setPlaylistProperty(aVar, title);
        } catch (Exception e10) {
            e10.toString();
            K6.a aVar2 = K6.a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            Ee.f.b(this.f7401f, message, aVar2, 12);
        }
    }

    @Override // J9.a
    public final void G() {
        C1727u0.e(this.f7406k, null);
        C1727u0.e(this.f7405j, null);
        this.f7404i.a();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    public final p064ci.c P(String str, G9.a aVar) {
        String str2;
        p064ci.c cVar = new p064ci.c();
        if (str.length() > 0) {
            cVar.put("playlist_name_key", str);
        }
        String str3 = (String) p042bi.v.m0(this.f7417x.f5160c);
        String strD = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str3.length() > 0) {
            cVar.put("playlist_rationale_key", str3);
        }
        K6.b bVarR = R();
        G9.f fVar = aVar.f5146b;
        if (bVarR != null) {
            if (bVarR != null) {
                str2 = bVarR.f10692a;
            } else {
                str2 = null;
            }
            if (!kotlin.jvm.internal.l.c(str2, fVar != null ? fVar.f5154a : null)) {
                if (fVar != null) {
                    AbstractC5005c.a aVar2 = AbstractC5005c.f58899d;
                    aVar2.getClass();
                    strD = aVar2.d(G9.f.Companion.serializer(), fVar);
                }
                cVar.put("playlist_safety_key", strD);
            }
        } else {
            String str4 = fVar != null ? fVar.f5154a : null;
            if (str4 == null || str4.length() == 0) {
                if (bVarR != null) {
                    str2 = bVarR.f10692a;
                } else {
                    str2 = null;
                }
                if (!kotlin.jvm.internal.l.c(str2, fVar != null ? fVar.f5154a : null)) {
                    if (fVar != null) {
                        AbstractC5005c.a aVar3 = AbstractC5005c.f58899d;
                        aVar3.getClass();
                        strD = aVar3.d(G9.f.Companion.serializer(), fVar);
                    }
                    cVar.put("playlist_safety_key", strD);
                }
            } else {
                if (fVar != null) {
                    AbstractC5005c.a aVar4 = AbstractC5005c.f58899d;
                    aVar4.getClass();
                    strD = aVar4.d(G9.f.Companion.serializer(), fVar);
                }
                cVar.put("playlist_safety_key", strD);
            }
        }
        return cVar.b();
    }

    public final K6.b R() {
        String strE = this.f7403h.e("playlist_safety_key");
        if (strE == null) {
            return null;
        }
        try {
            if (strE.length() == 0) {
                return null;
            }
            AbstractC5005c.a aVar = AbstractC5005c.f58899d;
            aVar.getClass();
            G9.f fVar = (G9.f) aVar.b(G9.f.Companion.serializer(), strE);
            return new K6.b(fVar.f5154a, fVar.f5155b, fVar.f5156c);
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    public final Pair S(ArrayList arrayList) {
        boolean z10;
        boolean z11;
        String string;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String id2 = (String) it.next();
            y yVar = this.f7403h;
            yVar.getClass();
            kotlin.jvm.internal.l.g(id2, "id");
            List<K9.g> listB = yVar.f7547a.f10723b.b();
            if (!(listB instanceof Collection) || !listB.isEmpty()) {
                Iterator<T> it2 = listB.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z11 = false;
                        break;
                    }
                    K9.g gVar = (K9.g) it2.next();
                    if (id2.equals(gVar.f10719c)) {
                        z10 = true;
                    } else {
                        Long l = gVar.f10720d;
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
                K9.j jVar = this.f7404i;
                jVar.getClass();
                K9.j.a aVar = jVar.f10733c.get(id2);
                if (!((aVar != null ? aVar.f10738d : 0) > 0)) {
                    arrayList2.add(id2);
                }
            }
            arrayList3.add(id2);
        }
        return new Pair(arrayList3, arrayList2);
    }

    public final boolean T() {
        SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = this.f7407m;
        return (sVPlaylistSessionSRef.isNull() || sVPlaylistSessionSRef.get() == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    public final void W(MediaApiResponse mediaApiResponse, boolean z10) throws Exception {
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
        if (mediaEntity == null || universalCloudLibraryId == null || A.Q(universalCloudLibraryId)) {
            Ee.f.b(this.f7401f, "selectContainer container is null", null, 14);
            return;
        }
        if (this.f7398c && !z10) {
            throw new Exception("Import - SmartPlaylist cannot be edited");
        }
        if (D(mediaEntity)) {
            mediaEntity.toString();
            Z();
            return;
        }
        i iVar = new i(mediaApiResponse, mediaEntity, z10, null);
        boolean z11 = mediaEntity instanceof LibraryPlaylist;
        C2505d c2505d = this.f7409o;
        if (z11) {
            this.f7400e.postValue(new com.apple.android.medialibrary.playlist.events.e(com.apple.android.medialibrary.playlist.events.f.a.START_PROCESSING_ITEMS));
            com.apple.android.medialibrary.results.l svQueryResults = mediaApiResponse.getSvQueryResults();
            if (svQueryResults != null) {
                svQueryResults.i();
            }
            this.f7414t = C1699g.c(c2505d, null, null, new g(iVar, null), 3);
            return;
        }
        boolean z12 = mediaEntity instanceof Playlist;
        if (z12 || (mediaEntity instanceof LibraryAlbum) || (mediaEntity instanceof Album)) {
            if (z12) {
                this.f7400e.postValue(new com.apple.android.medialibrary.playlist.events.e(com.apple.android.medialibrary.playlist.events.f.a.START_PROCESSING_ITEMS));
            }
            this.f7414t = C1699g.c(c2505d, null, null, new h(mediaApiResponse, iVar, null), 3);
        } else {
            Ee.f.b(this.f7401f, "Not supported container " + mediaEntity, null, 14);
        }
    }

    public final void Y(boolean z10) {
        if (!z10) {
            Z();
            return;
        }
        a();
        com.apple.android.medialibrary.playlist.events.d dVar = new com.apple.android.medialibrary.playlist.events.d(com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE);
        this.f7403h.g();
        this.f7400e.postValue(dVar);
    }

    public final void Z() {
        int iA = this.f7404i.b().a();
        y yVar = this.f7403h;
        yVar.g();
        yVar.g();
        this.f7400e.postValue(new com.apple.android.medialibrary.playlist.events.c(yVar.g() + iA));
    }

    @Override // J9.a
    public final void a() {
        K9.j jVar = this.f7404i;
        try {
            this.f7403h.a(jVar);
            com.apple.android.medialibrary.playlist.events.d dVar = new com.apple.android.medialibrary.playlist.events.d(com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE);
            this.f7403h.g();
            this.f7400e.postValue(dVar);
        } catch (Exception e10) {
            e10.toString();
            Ee.f fVar = this.f7401f;
            K6.a aVar = K6.a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            Ee.f.b(fVar, message, aVar, 12);
        } finally {
            jVar.a();
        }
    }

    @Override // J9.a
    public final Unit b() {
        C1699g.c(this.f7409o, null, null, new j(this, null), 3);
        return Unit.f62964a;
    }

    @Override // J9.a
    public final Unit c() {
        this.f7411q = C1699g.c(this.f7409o, null, null, new m(this, null), 3);
        return Unit.f62964a;
    }

    @Override // J9.a
    public final String d() {
        return this.f7417x.f5161d.f5221b.get();
    }

    @Override // J9.a
    public final boolean f(MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        K9.j jVar = this.f7404i;
        jVar.getClass();
        K9.j.a aVar = jVar.f10733c.get(mediaEntity.getId());
        return (aVar != null ? aVar.f10738d : 0) > 0;
    }

    @Override // J9.a
    public final void g(MediaApiResponse mediaApiResponse) {
        kotlin.jvm.internal.l.g(mediaApiResponse, "mediaApiResponse");
        this.f7414t = C1699g.a(this.f7409o, null, null, new c(mediaApiResponse, null), 3);
    }

    @Override // J9.a
    public final String getPlaylistProperty(J6.f.a propertyType) {
        kotlin.jvm.internal.l.g(propertyType, "propertyType");
        propertyType.toString();
        if (!T()) {
            V("getPlaylistProperty");
            return "";
        }
        Data.DataPtr playlistProperty = this.f7407m.get().getPlaylistProperty(propertyType.a());
        if ((playlistProperty != null ? playlistProperty.get() : null) == null || playlistProperty.get().getLength() <= 0) {
            return "";
        }
        String string = playlistProperty.get().toString();
        playlistProperty.deallocate();
        return string;
    }

    @Override // J9.a
    public final String h() {
        return this.f7417x.f5161d.f5222c.get();
    }

    @Override // J9.a
    public final Long i() {
        Attributes attributes;
        Long durationInMillis;
        y yVar = this.f7403h;
        int iG = yVar.g();
        long jLongValue = 0;
        for (int i10 = 0; i10 < iG; i10++) {
            K9.g gVarD = yVar.f7547a.f10723b.d(i10);
            MediaEntity mediaEntity = gVarD != null ? gVarD.f10721e : null;
            jLongValue += (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (durationInMillis = attributes.getDurationInMillis()) == null) ? 0L : durationInMillis.longValue();
        }
        return new Long(jLongValue / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
    }

    @Override // J9.a
    public final boolean isPlaylistVisible() {
        if (T()) {
            return this.f7407m.get().isPlaylistVisible();
        }
        V("isPlaylistVisible");
        return false;
    }

    @Override // J9.a
    public final Unit j(String str, K9.a aVar) {
        Thread.currentThread();
        Looper.getMainLooper().getThread();
        Thread.currentThread().getName();
        this.f7410p.e(C1699g.c(this.f7409o, null, I.LAZY, new n(this, aVar, str, null), 1));
        return Unit.f62964a;
    }

    @Override // J9.a
    public final MediaEntity k(int i10) {
        K9.g gVarD;
        if (!T() || (gVarD = this.f7403h.f7547a.f10723b.d(i10)) == null) {
            return null;
        }
        return gVarD.f10721e;
    }

    @Override // J9.a
    public final Object l(MediaEntity mediaEntity, PlaylistEditViewModel.l lVar) throws Exception {
        Q(this);
        Object objO = C1699g.a(this.f7409o, this.f7405j, null, new u(this, mediaEntity, null), 2).O(lVar);
        return objO == p129fi.a.COROUTINE_SUSPENDED ? objO : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // J9.a
    public final Object m(ArrayList arrayList, MediaEntity mediaEntity, boolean z10, final int i10, int i11, boolean z11, p150gi.c cVar) {
        r rVar;
        long j10;
        int size;
        final B b10;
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
        final d dVar = this;
        Ee.f fVar = dVar.f7401f;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i13 = rVar.l;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                rVar.l = i13 - Integer.MIN_VALUE;
            } else {
                rVar = new r(dVar, cVar);
            }
        } else {
            rVar = new r(dVar, cVar);
        }
        r rVar2 = rVar;
        Object obj = rVar2.f7524j;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i14 = rVar2.l;
        boolean z14 = true;
        if (i14 == 0) {
            p020ai.r.b(obj);
            arrayList.size();
            Thread.currentThread().getName();
            arrayList.size();
            Iterator it = arrayList.iterator();
            HashMap map = new HashMap();
            ArrayList arrayList2 = new ArrayList();
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.l.f(next, "next(...)");
                MediaEntity mediaEntity3 = (MediaEntity) next;
                LibraryAttributes libraryAttributes = mediaEntity3.getLibraryAttributes();
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                boolean z15 = ((itemLibraryAttributes == null || (endPointType2 = itemLibraryAttributes.getEndPointType()) == null || endPointType2.intValue() != 2) && (itemLibraryAttributes == null || (endPointType = itemLibraryAttributes.getEndPointType()) == null || endPointType.intValue() != 1)) ? false : true;
                if (dVar.f7399d && itemLibraryAttributes != null && itemLibraryAttributes.getAssetAdamId() == 0 && z15 && arrayList.size() == 1) {
                    Ee.f.b(fVar, "trying to add uploaded item to collaborative playlist.", null, 14);
                    return Unit.f62964a;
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
                Ee.f.b(fVar, "mediaEntities list is empty", null, 14);
                return Unit.f62964a;
            }
            arrayList.size();
            new ArrayList().addAll(map.keySet());
            dVar.f7413s = C1699g.c(dVar.f7409o, dVar.f7406k, null, new s(dVar, map, arrayList, null), 2);
            final Pair pairS = dVar.S(arrayList2);
            size = ((List) pairS.getFirst()).size();
            b10 = new B();
            b10.f62965a = true;
            if (size > 0) {
                final Semaphore semaphore = new Semaphore(0);
                OnDuplicatesDialogEvent onDuplicatesDialogEvent = new OnDuplicatesDialogEvent(((List) pairS.getSecond()).size(), arrayList.size(), new OnDuplicatesDialogEvent.a() { // from class: I9.a
                    @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a
                    public final void a(boolean z16) {
                        d dVar2 = this.f7385a;
                        String str = dVar2.f7402g;
                        Thread.currentThread().getName();
                        b10.f62965a = z16;
                        if (!z16) {
                            Thread.currentThread().getName();
                            dVar2.f7400e.postValue(new com.apple.android.medialibrary.playlist.events.a((String) ((List) pairS.getFirst()).get(0), i10));
                        }
                        semaphore.release();
                    }
                });
                Thread.currentThread().getName();
                dVar.f7400e.postValue(onDuplicatesDialogEvent);
                Xj.c cVar2 = Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                t tVar = new t(semaphore, null);
                rVar2.f7516a = dVar;
                rVar2.f7517b = arrayList;
                mediaEntity2 = mediaEntity;
                rVar2.f7518c = mediaEntity2;
                rVar2.f7519d = b10;
                z12 = z10;
                rVar2.f7520e = z12;
                i12 = i11;
                rVar2.f7522g = i12;
                z13 = z11;
                rVar2.f7521f = z13;
                rVar2.f7523h = size;
                rVar2.l = 1;
                if (C1699g.f(bVar, tVar, rVar2) == aVar) {
                    return aVar;
                }
            } else {
                mediaEntity2 = mediaEntity;
                z12 = z10;
                i12 = i11;
                z13 = z11;
                K.c(Log.d(dVar.f7402g, A.b.e("Select entity", Thread.currentThread().getName())));
            }
            list = arrayList;
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i15 = rVar2.f7523h;
            boolean z16 = rVar2.f7521f;
            int i16 = rVar2.f7522g;
            boolean z17 = rVar2.f7520e;
            B b11 = rVar2.f7519d;
            MediaEntity mediaEntity4 = rVar2.f7518c;
            list = rVar2.f7517b;
            d dVar2 = rVar2.f7516a;
            p020ai.r.b(obj);
            size = i15;
            z13 = z16;
            i12 = i16;
            b10 = b11;
            dVar = dVar2;
            j10 = 0;
            z12 = z17;
            mediaEntity2 = mediaEntity4;
        }
        if (size != 0 && !b10.f62965a) {
            z14 = false;
        }
        String str = dVar.f7402g;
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
                        kotlin.jvm.internal.l.d(id2);
                    } else {
                        id2 = universalCloudLibraryId;
                    }
                    K9.j jVar = dVar.f7404i;
                    jVar.getClass();
                    String id4 = mediaEntity5.getId();
                    if (id4 != null) {
                        Long persistentId2 = mediaEntity5.getPersistentId();
                        int i17 = i12;
                        jVar.c(id4, id2, persistentId2 != null ? persistentId2.longValue() : j10, mediaEntity5, i17);
                        i12 = i17;
                    } else {
                        Ee.f fVar2 = jVar.f10731a;
                        if (fVar2 != null) {
                            Ee.f.b(fVar2, "Id cannot be null when inserting to selection", null, 14);
                        }
                    }
                } else {
                    Ee.f.b(dVar.f7401f, "Id cannot be null in addEntities", null, 14);
                }
            }
            if (z13) {
                dVar.Y(z12);
            }
        }
        return Unit.f62964a;
    }

    @Override // J9.a
    public final void makePlaylistVisible(boolean z10) {
        if (!T()) {
            V("makePlaylistVisible");
            return;
        }
        try {
            this.f7407m.get().makePlaylistVisible(z10);
        } catch (Exception e10) {
            V("makePlaylistVisible I believe faulting not implemented message: " + e10.getMessage());
        }
    }

    @Override // J9.a
    public final void moveItemToIdx(int i10, int i11) {
        try {
            Q(this);
            this.f7403h.f(i10, i11);
            X(this, K9.b.MOVE, null, null, 14);
        } catch (Exception e10) {
            e10.toString();
            K6.a aVar = K6.a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            Ee.f.b(this.f7401f, message, aVar, 12);
        }
    }

    @Override // J9.a
    public final void n(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        C1699g.c(this.f7409o, this.f7405j, null, new C0067d(mediaEntity, mediaEntity2, null), 2);
    }

    @Override // J9.a
    public final int numOfItems() {
        return this.f7403h.g();
    }

    @Override // J9.a
    public final boolean o(String str) {
        if (str != null) {
            K9.j jVar = this.f7404i;
            jVar.getClass();
            K9.j.a aVar = jVar.f10733c.get(str);
            if ((aVar != null ? aVar.f10738d : 0) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // J9.a
    public final boolean p() {
        return this.f7403h.f7547a.f10723b.g();
    }

    @Override // J9.a
    public final long playlistPersistentID() {
        return T() ? this.f7407m.get().persistentID() : this.f7397b;
    }

    @Override // J9.a
    public final void q(List<Integer> list) throws Exception {
        list.size();
        Q(this);
        try {
            this.f7403h.h(list);
        } catch (Exception e10) {
            e10.toString();
            K6.a aVar = K6.a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            Ee.f.b(this.f7401f, message, aVar, 12);
        }
    }

    @Override // J9.a
    public final Unit r(PlaylistEditViewModel.m mVar) {
        y yVar = this.f7403h;
        try {
            if (yVar.f7547a.f10723b.g()) {
                yVar.f7547a.f10723b.h();
                y.d(yVar.f7547a.f10723b);
            }
            yVar.g();
            Y(true);
            X(this, K9.b.REDO, null, null, 14);
        } catch (Exception e10) {
            C1727u0.i(mVar.getContext());
            e10.toString();
            K6.a aVar = K6.a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            Ee.f.b(this.f7401f, message, aVar, 12);
        }
        return Unit.f62964a;
    }

    @Override // J9.a
    public final void release() {
        Objects.toString(this.w);
        if (this.f7408n.compareAndSet(false, true)) {
            C1699g.c(this.f7396a, this.l, null, new b(null), 2).G(new C9.k(this, 2));
        }
    }

    @Override // J9.a
    public final void removeItemAtIdx(int i10) throws Exception {
        Q(this);
        q(p042bi.o.p(Integer.valueOf(i10)));
    }

    @Override // J9.a
    public final String s() {
        return getPlaylistProperty(J6.f.a.PLAYLIST_NAME);
    }

    @Override // J9.a
    public final MutableLiveData sessionLiveData() {
        return this.f7400e;
    }

    @Override // J9.a
    public final SVMediaError setPlaylistProperty(J6.f.a propertyType, String str) {
        kotlin.jvm.internal.l.g(propertyType, "propertyType");
        propertyType.toString();
        SVMediaError sVMediaError = new SVMediaError(SVMediaError.a.NoError);
        if (str != null) {
            SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = this.f7407m;
            if (!sVPlaylistSessionSRef.isNull()) {
                if (!T()) {
                    V("setPlaylistProperty");
                    return sVMediaError;
                }
                byte[] bytes = str.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                Data.DataPtr dataPtrCreate = Data.DataPtr.create(bytes, bytes.length, true);
                MediaErr.MediaError playlistProperty = sVPlaylistSessionSRef.get().setPlaylistProperty(propertyType.a(), dataPtrCreate);
                dataPtrCreate.deallocate();
                return new SVMediaError(playlistProperty.errorCode());
            }
        }
        V("setPlaylistProperty maybe session null");
        return sVMediaError;
    }

    @Override // J9.a
    public final void t(J9.a.EnumC0078a moveState) {
        kotlin.jvm.internal.l.g(moveState, "moveState");
        moveState.toString();
        if (moveState == J9.a.EnumC0078a.END) {
            J9.a.EnumC0078a enumC0078a = J9.a.EnumC0078a.START;
        }
    }

    @Override // J9.a
    public final Unit u(PlaylistEditViewModel.s sVar) {
        y yVar = this.f7403h;
        try {
            if (yVar.f7547a.f10723b.c()) {
                yVar.f7547a.f10723b.i();
                y.d(yVar.f7547a.f10723b);
            }
            yVar.g();
            Y(true);
            X(this, K9.b.UNDO, null, null, 14);
        } catch (Exception e10) {
            C1727u0.i(sVar.getContext());
            e10.toString();
            K6.a aVar = K6.a.SESSION;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            Ee.f.b(this.f7401f, message, aVar, 12);
        }
        return Unit.f62964a;
    }

    @Override // J9.a
    public final CoverArtworkRecipe v() {
        return CoverArtworkRecipe.INSTANCE.createCoverArtworkRecipe(getPlaylistProperty(J6.f.a.PLAYLIST_COVER_ARTWORK_RECIPE));
    }

    @Override // J9.a
    public final void w(CoverArtworkRecipe recipe) {
        kotlin.jvm.internal.l.g(recipe, "recipe");
        setPlaylistProperty(J6.f.a.PLAYLIST_COVER_ARTWORK_RECIPE, recipe.pack());
        recipe.toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // J9.a
    public final Object x(Continuation<? super com.apple.android.medialibrary.results.c> continuation) throws Throwable {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f7435c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f7435c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objO = eVar.f7433a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f7435c;
        if (i11 == 0) {
            p020ai.r.b(objO);
            O oA = C1699g.a(this.f7396a, this.l, null, new f(null), 2);
            this.f7416v = oA;
            eVar.f7435c = 1;
            objO = oA.O(eVar);
            if (objO == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objO);
        }
        com.apple.android.medialibrary.results.c cVar = (com.apple.android.medialibrary.results.c) objO;
        return cVar == null ? new com.apple.android.medialibrary.results.c(new SVMediaError(SVMediaError.a.SavingPlaylistBusy)) : cVar;
    }

    @Override // J9.a
    public final J9.a.c y() {
        J9.a.c cVar = this.w.get();
        kotlin.jvm.internal.l.f(cVar, "get(...)");
        return cVar;
    }

    @Override // J9.a
    public final K9.i z() {
        return this.f7404i.b();
    }
}
