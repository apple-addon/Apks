package p320pa;

import Gj.w;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.N;
import Nj.Y;
import Xj.b;
import Xj.c;
import Y9.f;
import Y9.k;
import android.content.Context;
import android.media.AudioManager;
import com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf;
import com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt;
import com.apple.android.music.remoteclient.generated.CommandProtobuf;
import com.apple.android.music.remoteclient.generated.Container;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f68225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f68226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y9.e f68227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f68228d = e.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p381sa.f f68229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f68230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f68233i;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: pa.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.remoteclient.RemoteClient$ProtoSessionListener$stateDidChange$1", f = "RemoteClient.kt", l = {367}, m = "invokeSuspend")
        public static final class C0802a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f68235a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f68236b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0802a(e eVar, Continuation<? super C0802a> continuation) {
                super(2, continuation);
                this.f68236b = eVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0802a(this.f68236b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0802a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f68235a;
                if (i10 == 0) {
                    r.b(obj);
                    this.f68235a = 1;
                    if (e.a(this.f68236b, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        public a() {
        }

        public final void a(sa.f.a oldState, sa.f.a state) {
            l.g(oldState, "oldState");
            l.g(state, "newState");
            e eVar = e.this;
            String str = eVar.f68228d;
            oldState.toString();
            state.toString();
            if (oldState == sa.f.a.Negotiating && state == sa.f.a.Connected) {
                c cVar = Y.f13596a;
                C1699g.c(H.a(b.f26480b), null, null, new C0802a(eVar, null), 3);
            }
            f fVar = eVar.f68226b;
            fVar.getClass();
            l.g(oldState, "oldState");
            l.g(state, "state");
            if (state == sa.f.a.Connected) {
                fVar.a(new G7.f(fVar, 2));
                c cVar2 = Y.f13596a;
                C1699g.c(H.a(b.f26480b), null, null, new k(fVar, null), 3);
            }
        }
    }

    public e(Context context, f fVar, Y9.e eVar) {
        this.f68225a = context;
        this.f68226b = fVar;
        this.f68227c = eVar;
        p381sa.f fVar2 = new p381sa.f(new p381sa.l(context), new a());
        this.f68229e = fVar2;
        this.f68230f = new d(fVar2, eVar);
        this.f68231g = -1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(e eVar, p150gi.c cVar) {
        i iVar;
        eVar.getClass();
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f68255d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f68255d = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(eVar, cVar);
            }
        } else {
            iVar = new i(eVar, cVar);
        }
        Object objF = iVar.f68253b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f68255d;
        if (i11 == 0) {
            r.b(objF);
            iVar.f68252a = eVar;
            iVar.f68255d = 1;
            objF = eVar.f(iVar);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = iVar.f68252a;
            r.b(objF);
        }
        Float f10 = (Float) objF;
        if (f10 != null) {
            float fFloatValue = f10.floatValue();
            Object systemService = eVar.f68225a.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            l.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            eVar.f68231g = audioManager.getStreamVolume(3);
            audioManager.setStreamVolume(3, (int) (fFloatValue * streamMaxVolume), 0);
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final Object b(boolean z10, p150gi.c cVar) {
        f fVar;
        Exception e10;
        e eVar;
        e eVar2;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f68241e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f68241e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object objN = fVar.f68239c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f68241e;
        try {
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        e eVar3 = fVar.f68238b;
                        e eVar4 = fVar.f68237a;
                        r.b(objN);
                        eVar = eVar3;
                        this = eVar4;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        eVar2 = fVar.f68238b;
                        e eVar5 = fVar.f68237a;
                        r.b(objN);
                        z10 = eVar5;
                    }
                    eVar2.k((MediaRemoteMessageProtobuf) objN);
                    return Unit.f62964a;
                }
                r.b(objN);
                QueueEndActionProtobuf newEndAction = z10 != 0 ? QueueEndActionProtobuf.AutoPlay : QueueEndActionProtobuf.Reset;
                l.g(newEndAction, "newEndAction");
                CommandOptionsProtobufKt.Dsl.Companion companion = CommandOptionsProtobufKt.Dsl.INSTANCE;
                CommandOptionsProtobuf.Builder builderNewBuilder = CommandOptionsProtobuf.newBuilder();
                l.f(builderNewBuilder, "newBuilder(...)");
                CommandOptionsProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setQueueEndAction(newEndAction);
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM = p381sa.e.m(CommandProtobuf.CommandProtobuf_ChangeQueueEndAction, dsl_create._build());
                p381sa.f fVar2 = this.f68229e;
                fVar.f68237a = this;
                fVar.f68238b = this;
                fVar.f68241e = 1;
                objN = Gj.f.n(mediaRemoteMessageProtobufM, fVar2, fVar);
                if (objN != aVar) {
                    eVar = this;
                }
                return aVar;
                fVar.f68237a = this;
                fVar.f68238b = eVar;
                fVar.f68241e = 2;
                objN = ((N) objN).l(fVar);
                if (objN != aVar) {
                    e eVar6 = eVar;
                    z10 = this;
                    eVar2 = eVar6;
                    eVar2.k((MediaRemoteMessageProtobuf) objN);
                    return Unit.f62964a;
                }
                return aVar;
            } catch (Exception e11) {
                e10 = e11;
                z10.f68226b.b(e10);
            }
        } catch (Exception e12) {
            z10 = this;
            e10 = e12;
            z10.f68226b.b(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.apple.android.music.remoteclient.generated.RepeatModeProtobuf, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final Object c(RepeatModeProtobuf repeatModeProtobuf, p150gi.c cVar) {
        g gVar;
        e eVar;
        e eVar2;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f68246e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f68246e = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objN = gVar.f68244c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f68246e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    e eVar3 = gVar.f68243b;
                    e eVar4 = gVar.f68242a;
                    r.b(objN);
                    eVar = eVar3;
                    this = eVar4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eVar2 = gVar.f68243b;
                    e eVar5 = gVar.f68242a;
                    r.b(objN);
                    repeatModeProtobuf = eVar5;
                }
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            r.b(objN);
            Objects.toString(repeatModeProtobuf);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufE = p381sa.e.e(repeatModeProtobuf);
                p381sa.f fVar = this.f68229e;
                gVar.f68242a = this;
                gVar.f68243b = this;
                gVar.f68246e = 1;
                objN = Gj.f.n(mediaRemoteMessageProtobufE, fVar, gVar);
                if (objN != aVar) {
                    eVar = this;
                }
                return aVar;
            } catch (Exception e10) {
                repeatModeProtobuf = this;
                e = e10;
                repeatModeProtobuf.f68226b.b(e);
            }
            gVar.f68242a = this;
            gVar.f68243b = eVar;
            gVar.f68246e = 2;
            objN = ((N) objN).l(gVar);
            if (objN != aVar) {
                e eVar6 = eVar;
                repeatModeProtobuf = this;
                eVar2 = eVar6;
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            return aVar;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final Object d(ShuffleModeProtobuf shuffleModeProtobuf, p150gi.c cVar) {
        h hVar;
        e eVar;
        e eVar2;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f68251e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f68251e = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, cVar);
            }
        } else {
            hVar = new h(this, cVar);
        }
        Object objN = hVar.f68249c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f68251e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    e eVar3 = hVar.f68248b;
                    e eVar4 = hVar.f68247a;
                    r.b(objN);
                    eVar = eVar3;
                    this = eVar4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eVar2 = hVar.f68248b;
                    e eVar5 = hVar.f68247a;
                    r.b(objN);
                    shuffleModeProtobuf = eVar5;
                }
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            r.b(objN);
            Objects.toString(shuffleModeProtobuf);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufF = p381sa.e.f(shuffleModeProtobuf);
                p381sa.f fVar = this.f68229e;
                hVar.f68247a = this;
                hVar.f68248b = this;
                hVar.f68251e = 1;
                objN = Gj.f.n(mediaRemoteMessageProtobufF, fVar, hVar);
                if (objN != aVar) {
                    eVar = this;
                }
                return aVar;
            } catch (Exception e10) {
                shuffleModeProtobuf = this;
                e = e10;
                shuffleModeProtobuf.f68226b.b(e);
            }
            hVar.f68247a = this;
            hVar.f68248b = eVar;
            hVar.f68251e = 2;
            objN = ((N) objN).l(hVar);
            if (objN != aVar) {
                e eVar6 = eVar;
                shuffleModeProtobuf = this;
                eVar2 = eVar6;
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            return aVar;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable e(int i10, p150gi.c cVar) {
        j jVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i11 = jVar.f68259d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                jVar.f68259d = i11 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object objD = jVar.f68257b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = jVar.f68259d;
        if (i12 == 0) {
            r.b(objD);
            jVar.f68256a = this;
            jVar.f68259d = 1;
            objD = this.f68230f.d(i10, jVar);
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = jVar.f68256a;
            r.b(objD);
        }
        PlaybackQueueProtobuf queueProtobuf = (PlaybackQueueProtobuf) objD;
        p381sa.f fVar = this.f68229e;
        fVar.getClass();
        l.g(queueProtobuf, "queueProtobuf");
        F2.a.k(fVar.f75509e, queueProtobuf);
        queueProtobuf.getContentItemCount();
        queueProtobuf.getQueueIdentifier();
        queueProtobuf.getContentItemList().size();
        return queueProtobuf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        if (r8 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(p150gi.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p320pa.k
            if (r0 == 0) goto L13
            r0 = r8
            pa.k r0 = (p320pa.k) r0
            int r1 = r0.f68263d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68263d = r1
            goto L18
        L13:
            pa.k r0 = new pa.k
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f68261b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f68263d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            pa.e r7 = r0.f68260a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2c
            goto L86
        L2c:
            r8 = move-exception
            goto Lad
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            pa.e r7 = r0.f68260a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L2c
            goto L79
        L3d:
            p020ai.r.b(r8)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r8 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.INSTANCE     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r2 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()     // Catch: java.lang.Exception -> L2c
            java.lang.String r5 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r2, r5)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r8 = r8._create(r2)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r2 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_GetVolume     // Catch: java.lang.Exception -> L2c
            r8.setType(r2)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufKt$Dsl$Companion r2 = com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufKt.Dsl.INSTANCE     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder r6 = com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.newBuilder()     // Catch: java.lang.Exception -> L2c
            kotlin.jvm.internal.l.f(r6, r5)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufKt$Dsl r2 = r2._create(r6)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r2 = r2._build()     // Catch: java.lang.Exception -> L2c
            r8.setGetVolumeMessage(r2)     // Catch: java.lang.Exception -> L2c
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = r8._build()     // Catch: java.lang.Exception -> L2c
            sa.f r2 = r7.f68229e     // Catch: java.lang.Exception -> L2c
            r0.f68260a = r7     // Catch: java.lang.Exception -> L2c
            r0.f68263d = r4     // Catch: java.lang.Exception -> L2c
            java.lang.Object r8 = Gj.f.n(r8, r2, r0)     // Catch: java.lang.Exception -> L2c
            if (r8 != r1) goto L79
            goto L85
        L79:
            Nj.N r8 = (Nj.N) r8     // Catch: java.lang.Exception -> L2c
            r0.f68260a = r7     // Catch: java.lang.Exception -> L2c
            r0.f68263d = r3     // Catch: java.lang.Exception -> L2c
            java.lang.Object r8 = r8.l(r0)     // Catch: java.lang.Exception -> L2c
            if (r8 != r1) goto L86
        L85:
            return r1
        L86:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r8     // Catch: java.lang.Exception -> L2c
            boolean r0 = r8.hasError()     // Catch: java.lang.Exception -> L2c
            if (r0 != 0) goto Lb2
            boolean r0 = r8.hasGetVolumeResultMessage()     // Catch: java.lang.Exception -> L2c
            if (r0 == 0) goto Lb2
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r0 = r8.getGetVolumeResultMessage()     // Catch: java.lang.Exception -> L2c
            boolean r0 = r0.hasVolume()     // Catch: java.lang.Exception -> L2c
            if (r0 != 0) goto L9f
            goto Lb2
        L9f:
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r8 = r8.getGetVolumeResultMessage()     // Catch: java.lang.Exception -> L2c
            float r8 = r8.getVolume()     // Catch: java.lang.Exception -> L2c
            java.lang.Float r0 = new java.lang.Float     // Catch: java.lang.Exception -> L2c
            r0.<init>(r8)     // Catch: java.lang.Exception -> L2c
            return r0
        Lad:
            Y9.f r7 = r7.f68226b
            r7.b(r8)
        Lb2:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p320pa.e.f(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final Object g(Container.ContainerType containerType, ArrayList arrayList, p381sa.b bVar, String str, p150gi.c cVar) {
        l lVar;
        Object obj;
        e eVar;
        e eVar2;
        e eVar3;
        e eVar4;
        e eVar5 = this.f68229e;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i10 = lVar.f68269f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f68269f = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, cVar);
            }
        } else {
            lVar = new l(this, cVar);
        }
        Object obj2 = lVar.f68267d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f68269f;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    e eVar6 = lVar.f68266c;
                    e eVar7 = lVar.f68265b;
                    e eVar8 = lVar.f68264a;
                    r.b(obj2);
                    eVar = eVar6;
                    this = eVar8;
                    obj = obj2;
                    eVar2 = eVar7;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e eVar9 = lVar.f68266c;
                    e eVar10 = lVar.f68265b;
                    eVar3 = lVar.f68264a;
                    r.b(obj2);
                    eVar5 = eVar10;
                    eVar4 = eVar9;
                }
                eVar4.k((MediaRemoteMessageProtobuf) obj2);
                eVar3.f68233i = false;
                return Unit.f62964a;
            }
            r.b(obj2);
            Objects.toString(containerType);
            Objects.toString(arrayList);
            try {
                p320pa.a aVar2 = eVar5.f75514j;
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufI = p381sa.e.i(containerType, arrayList, bVar, str, aVar2 != null ? aVar2.f68198d : null, ((Boolean) this.f68227c.invoke()).booleanValue());
                lVar.f68264a = this;
                lVar.f68265b = this;
                lVar.f68266c = this;
                lVar.f68269f = 1;
                Object objN = Gj.f.n(mediaRemoteMessageProtobufI, eVar5, lVar);
                if (objN != aVar) {
                    e eVar11 = this;
                    obj = objN;
                    eVar = eVar11;
                    eVar2 = eVar11;
                }
                return aVar;
            } catch (Exception e10) {
                e = e10;
                eVar5 = this;
                eVar5.f68226b.b(e);
            }
            lVar.f68264a = this;
            lVar.f68265b = eVar2;
            lVar.f68266c = eVar;
            lVar.f68269f = 2;
            Object objL = ((N) obj).l(lVar);
            if (objL != aVar) {
                eVar3 = this;
                eVar4 = eVar;
                obj2 = objL;
                eVar5 = eVar2;
                eVar4.k((MediaRemoteMessageProtobuf) obj2);
                eVar3.f68233i = false;
                return Unit.f62964a;
            }
            return aVar;
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final ContentItemProtobuf h(int i10) {
        List<ContentItemProtobuf> contentItemList = this.f68230f.f68223c.getContentItemList();
        l.f(contentItemList, "getContentItemList(...)");
        return (ContentItemProtobuf) v.e0(i10, contentItemList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final Object i(String contentItemIdToOperateOn, String str, p150gi.c cVar) {
        m mVar;
        e eVar;
        e eVar2;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f68274e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f68274e = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object objN = mVar.f68272c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f68274e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    e eVar3 = mVar.f68271b;
                    e eVar4 = mVar.f68270a;
                    r.b(objN);
                    eVar = eVar3;
                    this = eVar4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eVar2 = mVar.f68271b;
                    e eVar5 = mVar.f68270a;
                    r.b(objN);
                    contentItemIdToOperateOn = eVar5;
                }
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            r.b(objN);
            try {
                l.g(contentItemIdToOperateOn, "contentItemIdToOperateOn");
                CommandOptionsProtobufKt.Dsl.Companion companion = CommandOptionsProtobufKt.Dsl.INSTANCE;
                CommandOptionsProtobuf.Builder builderNewBuilder = CommandOptionsProtobuf.newBuilder();
                l.f(builderNewBuilder, "newBuilder(...)");
                CommandOptionsProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setContentItemID(contentItemIdToOperateOn);
                if (str != null) {
                    dsl_create.setInsertAfterContentItemID(str);
                }
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM = p381sa.e.m(CommandProtobuf.CommandProtobuf_ReorderPlaybackQueue, dsl_create._build());
                p381sa.f fVar = this.f68229e;
                mVar.f68270a = this;
                mVar.f68271b = this;
                mVar.f68274e = 1;
                objN = Gj.f.n(mediaRemoteMessageProtobufM, fVar, mVar);
                if (objN != aVar) {
                    eVar = this;
                }
                return aVar;
            } catch (Exception e10) {
                contentItemIdToOperateOn = this;
                e = e10;
                contentItemIdToOperateOn.f68226b.b(e);
            }
            mVar.f68270a = this;
            mVar.f68271b = eVar;
            mVar.f68274e = 2;
            objN = ((N) objN).l(mVar);
            if (objN != aVar) {
                e eVar6 = eVar;
                contentItemIdToOperateOn = this;
                eVar2 = eVar6;
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            return aVar;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(p150gi.c cVar) {
        n nVar;
        Object obj;
        e eVar;
        e eVar2;
        Exception e10;
        e eVar3;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i10 = nVar.f68279e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f68279e = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, cVar);
            }
        } else {
            nVar = new n(this, cVar);
        }
        Object obj2 = nVar.f68277c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = nVar.f68279e;
        if (i11 == 0) {
            r.b(obj2);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM = p381sa.e.m(CommandProtobuf.CommandProtobuf_NextTrack, CommandOptionsProtobuf.newBuilder().build());
                p381sa.f fVar = this.f68229e;
                nVar.f68275a = this;
                nVar.f68276b = this;
                nVar.f68279e = 1;
                Object objN = Gj.f.n(mediaRemoteMessageProtobufM, fVar, nVar);
                if (objN != aVar) {
                    obj = objN;
                    eVar = this;
                }
                return aVar;
            } catch (Exception e11) {
                eVar2 = this;
                e10 = e11;
                eVar2.f68226b.b(e10);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar3 = nVar.f68276b;
                eVar2 = nVar.f68275a;
                try {
                    r.b(obj2);
                    eVar3.k((MediaRemoteMessageProtobuf) obj2);
                } catch (Exception e12) {
                    e10 = e12;
                    eVar2.f68226b.b(e10);
                }
                return Unit.f62964a;
            }
            e eVar4 = nVar.f68276b;
            e eVar5 = nVar.f68275a;
            try {
                r.b(obj2);
                eVar = eVar4;
                this = eVar5;
                obj = obj2;
            } catch (Exception e13) {
                e10 = e13;
                eVar2 = eVar5;
                eVar2.f68226b.b(e10);
            }
        }
        nVar.f68275a = this;
        nVar.f68276b = eVar;
        nVar.f68279e = 2;
        Object objL = ((N) obj).l(nVar);
        if (objL != aVar) {
            eVar2 = this;
            eVar3 = eVar;
            obj2 = objL;
            eVar3.k((MediaRemoteMessageProtobuf) obj2);
            return Unit.f62964a;
        }
        return aVar;
    }

    public final void k(MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf) {
        if (mediaRemoteMessageProtobuf.hasError()) {
            l.f(mediaRemoteMessageProtobuf.getError(), "getError(...)");
            this.f68226b.b(new RuntimeException(mediaRemoteMessageProtobuf.getError().getLocalizedDescription()));
            Unit unit = Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(p150gi.c cVar) {
        o oVar;
        Object obj;
        e eVar;
        e eVar2;
        Exception e10;
        e eVar3;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f68284e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f68284e = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        Object obj2 = oVar.f68282c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = oVar.f68284e;
        if (i11 == 0) {
            r.b(obj2);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM = p381sa.e.m(CommandProtobuf.CommandProtobuf_Pause, CommandOptionsProtobuf.newBuilder().build());
                p381sa.f fVar = this.f68229e;
                oVar.f68280a = this;
                oVar.f68281b = this;
                oVar.f68284e = 1;
                Object objN = Gj.f.n(mediaRemoteMessageProtobufM, fVar, oVar);
                if (objN != aVar) {
                    obj = objN;
                    eVar = this;
                }
                return aVar;
            } catch (Exception e11) {
                eVar2 = this;
                e10 = e11;
                eVar2.f68226b.b(e10);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar3 = oVar.f68281b;
                eVar2 = oVar.f68280a;
                try {
                    r.b(obj2);
                    eVar3.k((MediaRemoteMessageProtobuf) obj2);
                } catch (Exception e12) {
                    e10 = e12;
                    eVar2.f68226b.b(e10);
                }
                return Unit.f62964a;
            }
            e eVar4 = oVar.f68281b;
            e eVar5 = oVar.f68280a;
            try {
                r.b(obj2);
                eVar = eVar4;
                this = eVar5;
                obj = obj2;
            } catch (Exception e13) {
                e10 = e13;
                eVar2 = eVar5;
                eVar2.f68226b.b(e10);
            }
        }
        oVar.f68280a = this;
        oVar.f68281b = eVar;
        oVar.f68284e = 2;
        Object objL = ((N) obj).l(oVar);
        if (objL != aVar) {
            eVar2 = this;
            eVar3 = eVar;
            obj2 = objL;
            eVar3.k((MediaRemoteMessageProtobuf) obj2);
            return Unit.f62964a;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(p150gi.c cVar) {
        p pVar;
        Object obj;
        e eVar;
        e eVar2;
        Exception e10;
        e eVar3;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i10 = pVar.f68289e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f68289e = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, cVar);
            }
        } else {
            pVar = new p(this, cVar);
        }
        Object obj2 = pVar.f68287c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = pVar.f68289e;
        if (i11 == 0) {
            r.b(obj2);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM = p381sa.e.m(CommandProtobuf.CommandProtobuf_Play, CommandOptionsProtobuf.newBuilder().build());
                p381sa.f fVar = this.f68229e;
                pVar.f68285a = this;
                pVar.f68286b = this;
                pVar.f68289e = 1;
                Object objE = fVar.e(mediaRemoteMessageProtobufM, pVar);
                if (objE != aVar) {
                    obj = objE;
                    eVar = this;
                }
                return aVar;
            } catch (Exception e11) {
                eVar2 = this;
                e10 = e11;
                eVar2.f68226b.b(e10);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar3 = pVar.f68286b;
                eVar2 = pVar.f68285a;
                try {
                    r.b(obj2);
                    eVar3.k((MediaRemoteMessageProtobuf) obj2);
                } catch (Exception e12) {
                    e10 = e12;
                    eVar2.f68226b.b(e10);
                }
                return Unit.f62964a;
            }
            e eVar4 = pVar.f68286b;
            e eVar5 = pVar.f68285a;
            try {
                r.b(obj2);
                eVar = eVar4;
                this = eVar5;
                obj = obj2;
            } catch (Exception e13) {
                e10 = e13;
                eVar2 = eVar5;
                eVar2.f68226b.b(e10);
            }
        }
        pVar.f68285a = this;
        pVar.f68286b = eVar;
        pVar.f68289e = 2;
        Object objL = ((N) obj).l(pVar);
        if (objL != aVar) {
            eVar2 = this;
            eVar3 = eVar;
            obj2 = objL;
            eVar3.k((MediaRemoteMessageProtobuf) obj2);
            return Unit.f62964a;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(p150gi.c cVar) {
        q qVar;
        Object obj;
        e eVar;
        e eVar2;
        Exception e10;
        e eVar3;
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i10 = qVar.f68294e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f68294e = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(this, cVar);
            }
        } else {
            qVar = new q(this, cVar);
        }
        Object obj2 = qVar.f68292c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = qVar.f68294e;
        if (i11 == 0) {
            r.b(obj2);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM = p381sa.e.m(CommandProtobuf.CommandProtobuf_PreviousTrack, CommandOptionsProtobuf.newBuilder().build());
                p381sa.f fVar = this.f68229e;
                qVar.f68290a = this;
                qVar.f68291b = this;
                qVar.f68294e = 1;
                Object objN = Gj.f.n(mediaRemoteMessageProtobufM, fVar, qVar);
                if (objN != aVar) {
                    obj = objN;
                    eVar = this;
                }
                return aVar;
            } catch (Exception e11) {
                eVar2 = this;
                e10 = e11;
                eVar2.f68226b.b(e10);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar3 = qVar.f68291b;
                eVar2 = qVar.f68290a;
                try {
                    r.b(obj2);
                    eVar3.k((MediaRemoteMessageProtobuf) obj2);
                } catch (Exception e12) {
                    e10 = e12;
                    eVar2.f68226b.b(e10);
                }
                return Unit.f62964a;
            }
            e eVar4 = qVar.f68291b;
            e eVar5 = qVar.f68290a;
            try {
                r.b(obj2);
                eVar = eVar4;
                this = eVar5;
                obj = obj2;
            } catch (Exception e13) {
                e10 = e13;
                eVar2 = eVar5;
                eVar2.f68226b.b(e10);
            }
        }
        qVar.f68290a = this;
        qVar.f68291b = eVar;
        qVar.f68294e = 2;
        Object objL = ((N) obj).l(qVar);
        if (objL != aVar) {
            eVar2 = this;
            eVar3 = eVar;
            obj2 = objL;
            eVar3.k((MediaRemoteMessageProtobuf) obj2);
            return Unit.f62964a;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final Object o(String contentItemId, p150gi.c cVar) {
        r rVar;
        e eVar;
        e eVar2;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i10 = rVar.f68299e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f68299e = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(this, cVar);
            }
        } else {
            rVar = new r(this, cVar);
        }
        Object objN = rVar.f68297c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = rVar.f68299e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    e eVar3 = rVar.f68296b;
                    e eVar4 = rVar.f68295a;
                    r.b(objN);
                    eVar = eVar3;
                    this = eVar4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eVar2 = rVar.f68296b;
                    e eVar5 = rVar.f68295a;
                    r.b(objN);
                    contentItemId = eVar5;
                }
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            r.b(objN);
            try {
                l.g(contentItemId, "contentItemId");
                CommandOptionsProtobufKt.Dsl.Companion companion = CommandOptionsProtobufKt.Dsl.INSTANCE;
                CommandOptionsProtobuf.Builder builderNewBuilder = CommandOptionsProtobuf.newBuilder();
                l.f(builderNewBuilder, "newBuilder(...)");
                CommandOptionsProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setContentItemID(contentItemId);
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM = p381sa.e.m(CommandProtobuf.CommandProtobuf_RemoveFromPlaybackQueue, dsl_create._build());
                p381sa.f fVar = this.f68229e;
                rVar.f68295a = this;
                rVar.f68296b = this;
                rVar.f68299e = 1;
                objN = Gj.f.n(mediaRemoteMessageProtobufM, fVar, rVar);
                if (objN != aVar) {
                    eVar = this;
                }
                return aVar;
            } catch (Exception e10) {
                contentItemId = this;
                e = e10;
                contentItemId.f68226b.b(e);
            }
            rVar.f68295a = this;
            rVar.f68296b = eVar;
            rVar.f68299e = 2;
            objN = ((N) objN).l(rVar);
            if (objN != aVar) {
                e eVar6 = eVar;
                contentItemId = this;
                eVar2 = eVar6;
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            return aVar;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r0v14, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r0v15, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r0v16, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r1v0, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final Object p(String str, Container.ContainerType containerType, ArrayList arrayList, String str2, p150gi.c cVar) {
        s sVar;
        ?? r10;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r14;
        ?? r15;
        Object objL;
        ?? r16;
        ?? r17;
        ?? r18;
        ?? r19;
        ?? r20;
        ?? r21;
        Object objL2;
        ?? r22;
        ?? r23;
        ?? r24;
        ?? r25;
        ?? r26;
        ?? r27 = this;
        if (cVar instanceof s) {
            sVar = (s) cVar;
            int i10 = sVar.f68305f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sVar.f68305f = i10 - Integer.MIN_VALUE;
            } else {
                sVar = new s(r27, cVar);
            }
        } else {
            sVar = new s(r27, cVar);
        }
        ?? r28 = sVar.f68303d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = sVar.f68305f;
        try {
            try {
                if (i11 == 0) {
                    r.b(r28);
                    Objects.toString(containerType);
                    Objects.toString(arrayList);
                    Y9.e eVar = r27.f68227c;
                    p381sa.f fVar = r27.f68229e;
                    if (str == null || !w.E(str, "ra.", false)) {
                        boolean z10 = r27.f68232h;
                        p320pa.a aVar2 = fVar.f75514j;
                        MediaRemoteMessageProtobuf mediaRemoteMessageProtobufJ = p381sa.e.j(containerType, arrayList, z10, str2, aVar2 != null ? aVar2.f68198d : null, ((Boolean) eVar.invoke()).booleanValue(), Boolean.valueOf(r27.f68233i));
                        sVar.f68300a = r27;
                        sVar.f68301b = r27;
                        sVar.f68302c = r27;
                        sVar.f68305f = 3;
                        Object objN = Gj.f.n(mediaRemoteMessageProtobufJ, fVar, sVar);
                        if (objN != aVar) {
                            ?? r29 = r27;
                            r10 = objN;
                            r11 = r29;
                            r21 = r29;
                            r20 = r27;
                            sVar.f68300a = r20;
                            sVar.f68301b = r11;
                            sVar.f68302c = r21;
                            sVar.f68305f = 4;
                            objL2 = ((N) r10).l(sVar);
                            r28 = r11;
                            if (objL2 != aVar) {
                                r22 = r20;
                                r23 = r11;
                                r24 = objL2;
                                r26 = r21;
                                r26.k((MediaRemoteMessageProtobuf) r24);
                                r27 = r23;
                                r25 = r22;
                                r25.f68233i = false;
                            }
                        }
                    } else {
                        boolean z11 = r27.f68232h;
                        p320pa.a aVar3 = fVar.f75514j;
                        MediaRemoteMessageProtobuf mediaRemoteMessageProtobufK = p381sa.e.k(str, z11, aVar3 != null ? aVar3.f68198d : null, ((Boolean) eVar.invoke()).booleanValue());
                        sVar.f68300a = r27;
                        sVar.f68301b = r27;
                        sVar.f68302c = r27;
                        sVar.f68305f = 1;
                        Object objN2 = Gj.f.n(mediaRemoteMessageProtobufK, fVar, sVar);
                        if (objN2 != aVar) {
                            ?? r30 = r27;
                            r12 = objN2;
                            r13 = r30;
                            r15 = r30;
                            r14 = r27;
                            sVar.f68300a = r14;
                            sVar.f68301b = r13;
                            sVar.f68302c = r15;
                            sVar.f68305f = 2;
                            objL = ((N) r12).l(sVar);
                            r28 = r13;
                            if (objL != aVar) {
                                r16 = r14;
                                r17 = r13;
                                r18 = objL;
                                r19 = r15;
                                r19.k((MediaRemoteMessageProtobuf) r18);
                                r27 = r17;
                                r25 = r16;
                                r25.f68233i = false;
                            }
                        }
                    }
                    return aVar;
                }
                if (i11 == 1) {
                    e eVar2 = sVar.f68302c;
                    e eVar3 = sVar.f68301b;
                    e eVar4 = sVar.f68300a;
                    r.b(r28);
                    r13 = eVar3;
                    r14 = eVar4;
                    r12 = r28;
                    r15 = eVar2;
                    sVar.f68300a = r14;
                    sVar.f68301b = r13;
                    sVar.f68302c = r15;
                    sVar.f68305f = 2;
                    objL = ((N) r12).l(sVar);
                    r28 = r13;
                    if (objL != aVar) {
                        r16 = r14;
                        r17 = r13;
                        r18 = objL;
                        r19 = r15;
                    }
                    return aVar;
                }
                if (i11 != 2) {
                    if (i11 == 3) {
                        e eVar5 = sVar.f68302c;
                        e eVar6 = sVar.f68301b;
                        e eVar7 = sVar.f68300a;
                        r.b(r28);
                        r11 = eVar6;
                        r20 = eVar7;
                        r10 = r28;
                        r21 = eVar5;
                        sVar.f68300a = r20;
                        sVar.f68301b = r11;
                        sVar.f68302c = r21;
                        sVar.f68305f = 4;
                        objL2 = ((N) r10).l(sVar);
                        r28 = r11;
                        if (objL2 != aVar) {
                            r22 = r20;
                            r23 = r11;
                            r24 = objL2;
                            r26 = r21;
                        }
                        return aVar;
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e eVar8 = sVar.f68302c;
                    e eVar9 = sVar.f68301b;
                    e eVar10 = sVar.f68300a;
                    r.b(r28);
                    r26 = eVar8;
                    r23 = eVar9;
                    r24 = r28;
                    r22 = eVar10;
                    r26.k((MediaRemoteMessageProtobuf) r24);
                    r27 = r23;
                    r25 = r22;
                    r25.f68233i = false;
                } else {
                    e eVar11 = sVar.f68302c;
                    e eVar12 = sVar.f68301b;
                    e eVar13 = sVar.f68300a;
                    r.b(r28);
                    r19 = eVar11;
                    r17 = eVar12;
                    r18 = r28;
                    r16 = eVar13;
                }
                r19.k((MediaRemoteMessageProtobuf) r18);
                r27 = r17;
                r25 = r16;
                r25.f68233i = false;
            } catch (Exception e10) {
                e = e10;
                r27.f68226b.b(e);
            }
        } catch (Exception e11) {
            e = e11;
            r27 = r28;
            r27.f68226b.b(e);
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [double] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final Object q(double d10, p150gi.c cVar) {
        t tVar;
        e eVar;
        e eVar2;
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i10 = tVar.f68310e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f68310e = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(this, cVar);
            }
        } else {
            tVar = new t(this, cVar);
        }
        Object objN = tVar.f68308c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = tVar.f68310e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    e eVar3 = tVar.f68307b;
                    e eVar4 = tVar.f68306a;
                    r.b(objN);
                    eVar = eVar3;
                    this = eVar4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eVar2 = tVar.f68307b;
                    e eVar5 = tVar.f68306a;
                    r.b(objN);
                    d10 = eVar5;
                }
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            r.b(objN);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufH = p381sa.e.h(d10);
                p381sa.f fVar = this.f68229e;
                tVar.f68306a = this;
                tVar.f68307b = this;
                tVar.f68310e = 1;
                objN = Gj.f.n(mediaRemoteMessageProtobufH, fVar, tVar);
                if (objN != aVar) {
                    eVar = this;
                }
                return aVar;
            } catch (Exception e10) {
                d10 = this;
                e = e10;
                d10.f68226b.b(e);
            }
            tVar.f68306a = this;
            tVar.f68307b = eVar;
            tVar.f68310e = 2;
            objN = ((N) objN).l(tVar);
            if (objN != aVar) {
                e eVar6 = eVar;
                d10 = this;
                eVar2 = eVar6;
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            return aVar;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [float] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final Object r(float f10, p150gi.c cVar) {
        u uVar;
        e eVar;
        e eVar2;
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i10 = uVar.f68315e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                uVar.f68315e = i10 - Integer.MIN_VALUE;
            } else {
                uVar = new u(this, cVar);
            }
        } else {
            uVar = new u(this, cVar);
        }
        Object objN = uVar.f68313c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = uVar.f68315e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    e eVar3 = uVar.f68312b;
                    e eVar4 = uVar.f68311a;
                    r.b(objN);
                    eVar = eVar3;
                    this = eVar4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eVar2 = uVar.f68312b;
                    e eVar5 = uVar.f68311a;
                    r.b(objN);
                    f10 = eVar5;
                }
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            r.b(objN);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufL = p381sa.e.l(f10);
                p381sa.f fVar = this.f68229e;
                uVar.f68311a = this;
                uVar.f68312b = this;
                uVar.f68315e = 1;
                objN = Gj.f.n(mediaRemoteMessageProtobufL, fVar, uVar);
                if (objN != aVar) {
                    eVar = this;
                }
                return aVar;
            } catch (Exception e10) {
                f10 = this;
                e = e10;
                f10.f68226b.b(e);
            }
            uVar.f68311a = this;
            uVar.f68312b = eVar;
            uVar.f68315e = 2;
            objN = ((N) objN).l(uVar);
            if (objN != aVar) {
                e eVar6 = eVar;
                f10 = this;
                eVar2 = eVar6;
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            return aVar;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [pa.e] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final Object s(String str, p150gi.c cVar) {
        v vVar;
        e eVar;
        e eVar2;
        if (cVar instanceof v) {
            vVar = (v) cVar;
            int i10 = vVar.f68320e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVar.f68320e = i10 - Integer.MIN_VALUE;
            } else {
                vVar = new v(this, cVar);
            }
        } else {
            vVar = new v(this, cVar);
        }
        Object objN = vVar.f68318c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = vVar.f68320e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    e eVar3 = vVar.f68317b;
                    e eVar4 = vVar.f68316a;
                    r.b(objN);
                    eVar = eVar3;
                    this = eVar4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eVar2 = vVar.f68317b;
                    e eVar5 = vVar.f68316a;
                    r.b(objN);
                    str = eVar5;
                }
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            r.b(objN);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufG = p381sa.e.g(str);
                p381sa.f fVar = this.f68229e;
                vVar.f68316a = this;
                vVar.f68317b = this;
                vVar.f68320e = 1;
                objN = Gj.f.n(mediaRemoteMessageProtobufG, fVar, vVar);
                if (objN != aVar) {
                    eVar = this;
                }
                return aVar;
            } catch (Exception e10) {
                str = this;
                e = e10;
                str.f68226b.b(e);
            }
            vVar.f68316a = this;
            vVar.f68317b = eVar;
            vVar.f68320e = 2;
            objN = ((N) objN).l(vVar);
            if (objN != aVar) {
                e eVar6 = eVar;
                str = this;
                eVar2 = eVar6;
                eVar2.k((MediaRemoteMessageProtobuf) objN);
                return Unit.f62964a;
            }
            return aVar;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(p150gi.c cVar) {
        w wVar;
        Object obj;
        e eVar;
        e eVar2;
        Exception e10;
        e eVar3;
        if (cVar instanceof w) {
            wVar = (w) cVar;
            int i10 = wVar.f68325e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                wVar.f68325e = i10 - Integer.MIN_VALUE;
            } else {
                wVar = new w(this, cVar);
            }
        } else {
            wVar = new w(this, cVar);
        }
        Object obj2 = wVar.f68323c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = wVar.f68325e;
        if (i11 == 0) {
            r.b(obj2);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM = p381sa.e.m(CommandProtobuf.CommandProtobuf_Stop, CommandOptionsProtobuf.newBuilder().build());
                p381sa.f fVar = this.f68229e;
                wVar.f68321a = this;
                wVar.f68322b = this;
                wVar.f68325e = 1;
                Object objN = Gj.f.n(mediaRemoteMessageProtobufM, fVar, wVar);
                if (objN != aVar) {
                    obj = objN;
                    eVar = this;
                }
                return aVar;
            } catch (Exception e11) {
                eVar2 = this;
                e10 = e11;
                eVar2.f68226b.b(e10);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar3 = wVar.f68322b;
                eVar2 = wVar.f68321a;
                try {
                    r.b(obj2);
                    eVar3.k((MediaRemoteMessageProtobuf) obj2);
                } catch (Exception e12) {
                    e10 = e12;
                    eVar2.f68226b.b(e10);
                }
                return Unit.f62964a;
            }
            e eVar4 = wVar.f68322b;
            e eVar5 = wVar.f68321a;
            try {
                r.b(obj2);
                eVar = eVar4;
                this = eVar5;
                obj = obj2;
            } catch (Exception e13) {
                e10 = e13;
                eVar2 = eVar5;
                eVar2.f68226b.b(e10);
            }
        }
        wVar.f68321a = this;
        wVar.f68322b = eVar;
        wVar.f68325e = 2;
        Object objL = ((N) obj).l(wVar);
        if (objL != aVar) {
            eVar2 = this;
            eVar3 = eVar;
            obj2 = objL;
            eVar3.k((MediaRemoteMessageProtobuf) obj2);
            return Unit.f62964a;
        }
        return aVar;
    }
}
