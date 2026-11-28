package pa;

import ai.C8541r;
import android.content.Context;
import android.media.AudioManager;
import bi.C10083v;
import com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf;
import com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt;
import com.apple.android.music.remoteclient.generated.CommandProtobuf;
import com.apple.android.music.remoteclient.generated.Container;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf;
import com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufKt;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageType;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p111F2.C1236a;
import p137G7.C1578f;
import p149Gj.C1715f;
import p149Gj.C1732w;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4066N;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p507Y9.C7954e;
import p507Y9.C7955f;
import p507Y9.C7960k;
import p803oi.InterfaceC21237p;
import sa.C23137e;
import sa.C23138f;
import sa.C23144l;
import sa.EnumC23134b;

/* JADX INFO: renamed from: pa.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21550e {

    /* JADX INFO: renamed from: a */
    public final Context f69913a;

    /* JADX INFO: renamed from: b */
    public final C7955f f69914b;

    /* JADX INFO: renamed from: c */
    public final C7954e f69915c;

    /* JADX INFO: renamed from: d */
    public final String f69916d = C21550e.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    public final C23138f f69917e;

    /* JADX INFO: renamed from: f */
    public final C21549d f69918f;

    /* JADX INFO: renamed from: g */
    public int f69919g;

    /* JADX INFO: renamed from: h */
    public boolean f69920h;

    /* JADX INFO: renamed from: i */
    public boolean f69921i;

    /* JADX INFO: renamed from: pa.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: pa.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient$ProtoSessionListener$stateDidChange$1", m24904f = "RemoteClient.kt", m24905l = {367}, m24906m = "invokeSuspend")
        public static final class C26263a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f69923a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C21550e f69924b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26263a(C21550e c21550e, Continuation<? super C26263a> continuation) {
                super(2, continuation);
                this.f69924b = c21550e;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26263a(this.f69924b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26263a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f69923a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f69923a = 1;
                    if (C21550e.m28243a(this.f69924b, this) == enumC18475a) {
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

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m28263a(C23138f.a oldState, C23138f.a state) {
            C19981l.m26525g(oldState, "oldState");
            C19981l.m26525g(state, "newState");
            C21550e c21550e = C21550e.this;
            String str = c21550e.f69916d;
            oldState.toString();
            state.toString();
            if (oldState == C23138f.a.Negotiating && state == C23138f.a.Connected) {
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C26263a(c21550e, null), 3);
            }
            C7955f c7955f = c21550e.f69914b;
            c7955f.getClass();
            C19981l.m26525g(oldState, "oldState");
            C19981l.m26525g(state, "state");
            if (state == C23138f.a.Connected) {
                c7955f.m10411a(new C1578f(c7955f, 2));
                C7858c c7858c2 = C4087Y.f13770a;
                C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C7960k(c7955f, null), 3);
            }
        }
    }

    public C21550e(Context context, C7955f c7955f, C7954e c7954e) {
        this.f69913a = context;
        this.f69914b = c7955f;
        this.f69915c = c7954e;
        C23138f c23138f = new C23138f(new C23144l(context), new a());
        this.f69917e = c23138f;
        this.f69918f = new C21549d(c23138f, c7954e);
        this.f69919g = -1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m28243a(C21550e c21550e, AbstractC18775c abstractC18775c) {
        C21554i c21554i;
        c21550e.getClass();
        if (abstractC18775c instanceof C21554i) {
            c21554i = (C21554i) abstractC18775c;
            int i10 = c21554i.f69943d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21554i.f69943d = i10 - Integer.MIN_VALUE;
            } else {
                c21554i = new C21554i(c21550e, abstractC18775c);
            }
        } else {
            c21554i = new C21554i(c21550e, abstractC18775c);
        }
        Object objM28248f = c21554i.f69941b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21554i.f69943d;
        if (i11 == 0) {
            C8541r.m11034b(objM28248f);
            c21554i.f69940a = c21550e;
            c21554i.f69943d = 1;
            objM28248f = c21550e.m28248f(c21554i);
            if (objM28248f == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c21550e = c21554i.f69940a;
            C8541r.m11034b(objM28248f);
        }
        Float f10 = (Float) objM28248f;
        if (f10 != null) {
            float fFloatValue = f10.floatValue();
            Object systemService = c21550e.f69913a.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            C19981l.m26523e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            c21550e.f69919g = audioManager.getStreamVolume(3);
            audioManager.setStreamVolume(3, (int) (fFloatValue * streamMaxVolume), 0);
        }
        return Unit.f64582a;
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
    /* JADX INFO: renamed from: b */
    public final Object m28244b(boolean z10, AbstractC18775c abstractC18775c) {
        C21551f c21551f;
        Exception e10;
        C21550e c21550e;
        C21550e c21550e2;
        if (abstractC18775c instanceof C21551f) {
            c21551f = (C21551f) abstractC18775c;
            int i10 = c21551f.f69929e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21551f.f69929e = i10 - Integer.MIN_VALUE;
            } else {
                c21551f = new C21551f(this, abstractC18775c);
            }
        } else {
            c21551f = new C21551f(this, abstractC18775c);
        }
        Object objM2928n = c21551f.f69927c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21551f.f69929e;
        try {
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        C21550e c21550e3 = c21551f.f69926b;
                        C21550e c21550e4 = c21551f.f69925a;
                        C8541r.m11034b(objM2928n);
                        c21550e = c21550e3;
                        this = c21550e4;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c21550e2 = c21551f.f69926b;
                        C21550e c21550e5 = c21551f.f69925a;
                        C8541r.m11034b(objM2928n);
                        z10 = c21550e5;
                    }
                    c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                    return Unit.f64582a;
                }
                C8541r.m11034b(objM2928n);
                QueueEndActionProtobuf newEndAction = z10 != 0 ? QueueEndActionProtobuf.AutoPlay : QueueEndActionProtobuf.Reset;
                C19981l.m26525g(newEndAction, "newEndAction");
                CommandOptionsProtobufKt.Dsl.Companion companion = CommandOptionsProtobufKt.Dsl.INSTANCE;
                CommandOptionsProtobuf.Builder builderNewBuilder = CommandOptionsProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
                CommandOptionsProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setQueueEndAction(newEndAction);
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29454m = C23137e.m29454m(CommandProtobuf.CommandProtobuf_ChangeQueueEndAction, dsl_create._build());
                C23138f c23138f = this.f69917e;
                c21551f.f69925a = this;
                c21551f.f69926b = this;
                c21551f.f69929e = 1;
                objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29454m, c23138f, c21551f);
                if (objM2928n != enumC18475a) {
                    c21550e = this;
                }
                return enumC18475a;
                c21551f.f69925a = this;
                c21551f.f69926b = c21550e;
                c21551f.f69929e = 2;
                objM2928n = ((InterfaceC4066N) objM2928n).mo6171l(c21551f);
                if (objM2928n != enumC18475a) {
                    C21550e c21550e6 = c21550e;
                    z10 = this;
                    c21550e2 = c21550e6;
                    c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                    return Unit.f64582a;
                }
                return enumC18475a;
            } catch (Exception e11) {
                e10 = e11;
                z10.f69914b.m10412b(e10);
            }
        } catch (Exception e12) {
            z10 = this;
            e10 = e12;
            z10.f69914b.m10412b(e10);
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
    /* JADX INFO: renamed from: c */
    public final Object m28245c(RepeatModeProtobuf repeatModeProtobuf, AbstractC18775c abstractC18775c) {
        C21552g c21552g;
        C21550e c21550e;
        C21550e c21550e2;
        if (abstractC18775c instanceof C21552g) {
            c21552g = (C21552g) abstractC18775c;
            int i10 = c21552g.f69934e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21552g.f69934e = i10 - Integer.MIN_VALUE;
            } else {
                c21552g = new C21552g(this, abstractC18775c);
            }
        } else {
            c21552g = new C21552g(this, abstractC18775c);
        }
        Object objM2928n = c21552g.f69932c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21552g.f69934e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C21550e c21550e3 = c21552g.f69931b;
                    C21550e c21550e4 = c21552g.f69930a;
                    C8541r.m11034b(objM2928n);
                    c21550e = c21550e3;
                    this = c21550e4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c21550e2 = c21552g.f69931b;
                    C21550e c21550e5 = c21552g.f69930a;
                    C8541r.m11034b(objM2928n);
                    repeatModeProtobuf = c21550e5;
                }
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            C8541r.m11034b(objM2928n);
            Objects.toString(repeatModeProtobuf);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29446e = C23137e.m29446e(repeatModeProtobuf);
                C23138f c23138f = this.f69917e;
                c21552g.f69930a = this;
                c21552g.f69931b = this;
                c21552g.f69934e = 1;
                objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29446e, c23138f, c21552g);
                if (objM2928n != enumC18475a) {
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e10) {
                repeatModeProtobuf = this;
                e = e10;
                repeatModeProtobuf.f69914b.m10412b(e);
            }
            c21552g.f69930a = this;
            c21552g.f69931b = c21550e;
            c21552g.f69934e = 2;
            objM2928n = ((InterfaceC4066N) objM2928n).mo6171l(c21552g);
            if (objM2928n != enumC18475a) {
                C21550e c21550e6 = c21550e;
                repeatModeProtobuf = this;
                c21550e2 = c21550e6;
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            return enumC18475a;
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
    /* JADX INFO: renamed from: d */
    public final Object m28246d(ShuffleModeProtobuf shuffleModeProtobuf, AbstractC18775c abstractC18775c) {
        C21553h c21553h;
        C21550e c21550e;
        C21550e c21550e2;
        if (abstractC18775c instanceof C21553h) {
            c21553h = (C21553h) abstractC18775c;
            int i10 = c21553h.f69939e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21553h.f69939e = i10 - Integer.MIN_VALUE;
            } else {
                c21553h = new C21553h(this, abstractC18775c);
            }
        } else {
            c21553h = new C21553h(this, abstractC18775c);
        }
        Object objM2928n = c21553h.f69937c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21553h.f69939e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C21550e c21550e3 = c21553h.f69936b;
                    C21550e c21550e4 = c21553h.f69935a;
                    C8541r.m11034b(objM2928n);
                    c21550e = c21550e3;
                    this = c21550e4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c21550e2 = c21553h.f69936b;
                    C21550e c21550e5 = c21553h.f69935a;
                    C8541r.m11034b(objM2928n);
                    shuffleModeProtobuf = c21550e5;
                }
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            C8541r.m11034b(objM2928n);
            Objects.toString(shuffleModeProtobuf);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29447f = C23137e.m29447f(shuffleModeProtobuf);
                C23138f c23138f = this.f69917e;
                c21553h.f69935a = this;
                c21553h.f69936b = this;
                c21553h.f69939e = 1;
                objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29447f, c23138f, c21553h);
                if (objM2928n != enumC18475a) {
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e10) {
                shuffleModeProtobuf = this;
                e = e10;
                shuffleModeProtobuf.f69914b.m10412b(e);
            }
            c21553h.f69935a = this;
            c21553h.f69936b = c21550e;
            c21553h.f69939e = 2;
            objM2928n = ((InterfaceC4066N) objM2928n).mo6171l(c21553h);
            if (objM2928n != enumC18475a) {
                C21550e c21550e6 = c21550e;
                shuffleModeProtobuf = this;
                c21550e2 = c21550e6;
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            return enumC18475a;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Serializable m28247e(int i10, AbstractC18775c abstractC18775c) {
        C21555j c21555j;
        if (abstractC18775c instanceof C21555j) {
            c21555j = (C21555j) abstractC18775c;
            int i11 = c21555j.f69947d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c21555j.f69947d = i11 - Integer.MIN_VALUE;
            } else {
                c21555j = new C21555j(this, abstractC18775c);
            }
        } else {
            c21555j = new C21555j(this, abstractC18775c);
        }
        Object objM28242d = c21555j.f69945b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c21555j.f69947d;
        if (i12 == 0) {
            C8541r.m11034b(objM28242d);
            c21555j.f69944a = this;
            c21555j.f69947d = 1;
            objM28242d = this.f69918f.m28242d(i10, c21555j);
            if (objM28242d == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c21555j.f69944a;
            C8541r.m11034b(objM28242d);
        }
        PlaybackQueueProtobuf queueProtobuf = (PlaybackQueueProtobuf) objM28242d;
        C23138f c23138f = this.f69917e;
        c23138f.getClass();
        C19981l.m26525g(queueProtobuf, "queueProtobuf");
        C1236a.m2159k(c23138f.f77241e, queueProtobuf);
        queueProtobuf.getContentItemCount();
        queueProtobuf.getQueueIdentifier();
        queueProtobuf.getContentItemList().size();
        return queueProtobuf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        if (r8 == r1) goto L28;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m28248f(AbstractC18775c abstractC18775c) {
        C21556k c21556k;
        if (abstractC18775c instanceof C21556k) {
            c21556k = (C21556k) abstractC18775c;
            int i10 = c21556k.f69951d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21556k.f69951d = i10 - Integer.MIN_VALUE;
            } else {
                c21556k = new C21556k(this, abstractC18775c);
            }
        } else {
            c21556k = new C21556k(this, abstractC18775c);
        }
        Object objM2928n = c21556k.f69949b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21556k.f69951d;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    this = c21556k.f69948a;
                    C8541r.m11034b(objM2928n);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = c21556k.f69948a;
                    C8541r.m11034b(objM2928n);
                }
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf = (MediaRemoteMessageProtobuf) objM2928n;
                if (!mediaRemoteMessageProtobuf.hasError() && mediaRemoteMessageProtobuf.hasGetVolumeResultMessage() && mediaRemoteMessageProtobuf.getGetVolumeResultMessage().hasVolume()) {
                    return new Float(mediaRemoteMessageProtobuf.getGetVolumeResultMessage().getVolume());
                }
                return null;
            }
            C8541r.m11034b(objM2928n);
            MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
            MediaRemoteMessageProtobuf.Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
            C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
            MediaRemoteMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
            dsl_create.setType(MediaRemoteMessageType.MediaRemoteMessageType_GetVolume);
            GetVolumeMessageProtobufKt.Dsl.Companion companion2 = GetVolumeMessageProtobufKt.Dsl.INSTANCE;
            GetVolumeMessageProtobuf.Builder builderNewBuilder2 = GetVolumeMessageProtobuf.newBuilder();
            C19981l.m26524f(builderNewBuilder2, "newBuilder(...)");
            dsl_create.setGetVolumeMessage(companion2._create(builderNewBuilder2)._build());
            MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf_build = dsl_create._build();
            C23138f c23138f = this.f69917e;
            c21556k.f69948a = this;
            c21556k.f69951d = 1;
            objM2928n = C1715f.m2928n(mediaRemoteMessageProtobuf_build, c23138f, c21556k);
            if (objM2928n == enumC18475a) {
            }
            return enumC18475a;
            c21556k.f69948a = this;
            c21556k.f69951d = 2;
            objM2928n = ((InterfaceC4066N) objM2928n).mo6171l(c21556k);
        } catch (Exception e10) {
            this.f69914b.m10412b(e10);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX INFO: renamed from: g */
    public final Object m28249g(Container.ContainerType containerType, ArrayList arrayList, EnumC23134b enumC23134b, String str, AbstractC18775c abstractC18775c) {
        C21557l c21557l;
        Object obj;
        C21550e c21550e;
        C21550e c21550e2;
        C21550e c21550e3;
        C21550e c21550e4;
        C21550e c21550e5 = this.f69917e;
        if (abstractC18775c instanceof C21557l) {
            c21557l = (C21557l) abstractC18775c;
            int i10 = c21557l.f69957f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21557l.f69957f = i10 - Integer.MIN_VALUE;
            } else {
                c21557l = new C21557l(this, abstractC18775c);
            }
        } else {
            c21557l = new C21557l(this, abstractC18775c);
        }
        Object obj2 = c21557l.f69955d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21557l.f69957f;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C21550e c21550e6 = c21557l.f69954c;
                    C21550e c21550e7 = c21557l.f69953b;
                    C21550e c21550e8 = c21557l.f69952a;
                    C8541r.m11034b(obj2);
                    c21550e = c21550e6;
                    this = c21550e8;
                    obj = obj2;
                    c21550e2 = c21550e7;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C21550e c21550e9 = c21557l.f69954c;
                    C21550e c21550e10 = c21557l.f69953b;
                    c21550e3 = c21557l.f69952a;
                    C8541r.m11034b(obj2);
                    c21550e5 = c21550e10;
                    c21550e4 = c21550e9;
                }
                c21550e4.m28253k((MediaRemoteMessageProtobuf) obj2);
                c21550e3.f69921i = false;
                return Unit.f64582a;
            }
            C8541r.m11034b(obj2);
            Objects.toString(containerType);
            Objects.toString(arrayList);
            try {
                C21546a c21546a = c21550e5.f77246j;
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29450i = C23137e.m29450i(containerType, arrayList, enumC23134b, str, c21546a != null ? c21546a.f69885d : null, ((Boolean) this.f69915c.invoke()).booleanValue());
                c21557l.f69952a = this;
                c21557l.f69953b = this;
                c21557l.f69954c = this;
                c21557l.f69957f = 1;
                Object objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29450i, c21550e5, c21557l);
                if (objM2928n != enumC18475a) {
                    C21550e c21550e11 = this;
                    obj = objM2928n;
                    c21550e = c21550e11;
                    c21550e2 = c21550e11;
                }
                return enumC18475a;
            } catch (Exception e10) {
                e = e10;
                c21550e5 = this;
                c21550e5.f69914b.m10412b(e);
            }
            c21557l.f69952a = this;
            c21557l.f69953b = c21550e2;
            c21557l.f69954c = c21550e;
            c21557l.f69957f = 2;
            Object objMo6171l = ((InterfaceC4066N) obj).mo6171l(c21557l);
            if (objMo6171l != enumC18475a) {
                c21550e3 = this;
                c21550e4 = c21550e;
                obj2 = objMo6171l;
                c21550e5 = c21550e2;
                c21550e4.m28253k((MediaRemoteMessageProtobuf) obj2);
                c21550e3.f69921i = false;
                return Unit.f64582a;
            }
            return enumC18475a;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: h */
    public final ContentItemProtobuf m28250h(int i10) {
        List<ContentItemProtobuf> contentItemList = this.f69918f.f69911c.getContentItemList();
        C19981l.m26524f(contentItemList, "getContentItemList(...)");
        return (ContentItemProtobuf) C10083v.m14449e0(i10, contentItemList);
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
    /* JADX INFO: renamed from: i */
    public final Object m28251i(String contentItemIdToOperateOn, String str, AbstractC18775c abstractC18775c) {
        C21558m c21558m;
        C21550e c21550e;
        C21550e c21550e2;
        if (abstractC18775c instanceof C21558m) {
            c21558m = (C21558m) abstractC18775c;
            int i10 = c21558m.f69962e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21558m.f69962e = i10 - Integer.MIN_VALUE;
            } else {
                c21558m = new C21558m(this, abstractC18775c);
            }
        } else {
            c21558m = new C21558m(this, abstractC18775c);
        }
        Object objM2928n = c21558m.f69960c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21558m.f69962e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C21550e c21550e3 = c21558m.f69959b;
                    C21550e c21550e4 = c21558m.f69958a;
                    C8541r.m11034b(objM2928n);
                    c21550e = c21550e3;
                    this = c21550e4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c21550e2 = c21558m.f69959b;
                    C21550e c21550e5 = c21558m.f69958a;
                    C8541r.m11034b(objM2928n);
                    contentItemIdToOperateOn = c21550e5;
                }
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            C8541r.m11034b(objM2928n);
            try {
                C19981l.m26525g(contentItemIdToOperateOn, "contentItemIdToOperateOn");
                CommandOptionsProtobufKt.Dsl.Companion companion = CommandOptionsProtobufKt.Dsl.INSTANCE;
                CommandOptionsProtobuf.Builder builderNewBuilder = CommandOptionsProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
                CommandOptionsProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setContentItemID(contentItemIdToOperateOn);
                if (str != null) {
                    dsl_create.setInsertAfterContentItemID(str);
                }
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29454m = C23137e.m29454m(CommandProtobuf.CommandProtobuf_ReorderPlaybackQueue, dsl_create._build());
                C23138f c23138f = this.f69917e;
                c21558m.f69958a = this;
                c21558m.f69959b = this;
                c21558m.f69962e = 1;
                objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29454m, c23138f, c21558m);
                if (objM2928n != enumC18475a) {
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e10) {
                contentItemIdToOperateOn = this;
                e = e10;
                contentItemIdToOperateOn.f69914b.m10412b(e);
            }
            c21558m.f69958a = this;
            c21558m.f69959b = c21550e;
            c21558m.f69962e = 2;
            objM2928n = ((InterfaceC4066N) objM2928n).mo6171l(c21558m);
            if (objM2928n != enumC18475a) {
                C21550e c21550e6 = c21550e;
                contentItemIdToOperateOn = this;
                c21550e2 = c21550e6;
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            return enumC18475a;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m28252j(AbstractC18775c abstractC18775c) {
        C21559n c21559n;
        Object obj;
        C21550e c21550e;
        C21550e c21550e2;
        Exception e10;
        C21550e c21550e3;
        if (abstractC18775c instanceof C21559n) {
            c21559n = (C21559n) abstractC18775c;
            int i10 = c21559n.f69967e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21559n.f69967e = i10 - Integer.MIN_VALUE;
            } else {
                c21559n = new C21559n(this, abstractC18775c);
            }
        } else {
            c21559n = new C21559n(this, abstractC18775c);
        }
        Object obj2 = c21559n.f69965c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21559n.f69967e;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29454m = C23137e.m29454m(CommandProtobuf.CommandProtobuf_NextTrack, CommandOptionsProtobuf.newBuilder().build());
                C23138f c23138f = this.f69917e;
                c21559n.f69963a = this;
                c21559n.f69964b = this;
                c21559n.f69967e = 1;
                Object objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29454m, c23138f, c21559n);
                if (objM2928n != enumC18475a) {
                    obj = objM2928n;
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e11) {
                c21550e2 = this;
                e10 = e11;
                c21550e2.f69914b.m10412b(e10);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c21550e3 = c21559n.f69964b;
                c21550e2 = c21559n.f69963a;
                try {
                    C8541r.m11034b(obj2);
                    c21550e3.m28253k((MediaRemoteMessageProtobuf) obj2);
                } catch (Exception e12) {
                    e10 = e12;
                    c21550e2.f69914b.m10412b(e10);
                }
                return Unit.f64582a;
            }
            C21550e c21550e4 = c21559n.f69964b;
            C21550e c21550e5 = c21559n.f69963a;
            try {
                C8541r.m11034b(obj2);
                c21550e = c21550e4;
                this = c21550e5;
                obj = obj2;
            } catch (Exception e13) {
                e10 = e13;
                c21550e2 = c21550e5;
                c21550e2.f69914b.m10412b(e10);
            }
        }
        c21559n.f69963a = this;
        c21559n.f69964b = c21550e;
        c21559n.f69967e = 2;
        Object objMo6171l = ((InterfaceC4066N) obj).mo6171l(c21559n);
        if (objMo6171l != enumC18475a) {
            c21550e2 = this;
            c21550e3 = c21550e;
            obj2 = objMo6171l;
            c21550e3.m28253k((MediaRemoteMessageProtobuf) obj2);
            return Unit.f64582a;
        }
        return enumC18475a;
    }

    /* JADX INFO: renamed from: k */
    public final void m28253k(MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf) {
        if (mediaRemoteMessageProtobuf.hasError()) {
            C19981l.m26524f(mediaRemoteMessageProtobuf.getError(), "getError(...)");
            this.f69914b.m10412b(new RuntimeException(mediaRemoteMessageProtobuf.getError().getLocalizedDescription()));
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m28254l(AbstractC18775c abstractC18775c) {
        C21560o c21560o;
        Object obj;
        C21550e c21550e;
        C21550e c21550e2;
        Exception e10;
        C21550e c21550e3;
        if (abstractC18775c instanceof C21560o) {
            c21560o = (C21560o) abstractC18775c;
            int i10 = c21560o.f69972e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21560o.f69972e = i10 - Integer.MIN_VALUE;
            } else {
                c21560o = new C21560o(this, abstractC18775c);
            }
        } else {
            c21560o = new C21560o(this, abstractC18775c);
        }
        Object obj2 = c21560o.f69970c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21560o.f69972e;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29454m = C23137e.m29454m(CommandProtobuf.CommandProtobuf_Pause, CommandOptionsProtobuf.newBuilder().build());
                C23138f c23138f = this.f69917e;
                c21560o.f69968a = this;
                c21560o.f69969b = this;
                c21560o.f69972e = 1;
                Object objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29454m, c23138f, c21560o);
                if (objM2928n != enumC18475a) {
                    obj = objM2928n;
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e11) {
                c21550e2 = this;
                e10 = e11;
                c21550e2.f69914b.m10412b(e10);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c21550e3 = c21560o.f69969b;
                c21550e2 = c21560o.f69968a;
                try {
                    C8541r.m11034b(obj2);
                    c21550e3.m28253k((MediaRemoteMessageProtobuf) obj2);
                } catch (Exception e12) {
                    e10 = e12;
                    c21550e2.f69914b.m10412b(e10);
                }
                return Unit.f64582a;
            }
            C21550e c21550e4 = c21560o.f69969b;
            C21550e c21550e5 = c21560o.f69968a;
            try {
                C8541r.m11034b(obj2);
                c21550e = c21550e4;
                this = c21550e5;
                obj = obj2;
            } catch (Exception e13) {
                e10 = e13;
                c21550e2 = c21550e5;
                c21550e2.f69914b.m10412b(e10);
            }
        }
        c21560o.f69968a = this;
        c21560o.f69969b = c21550e;
        c21560o.f69972e = 2;
        Object objMo6171l = ((InterfaceC4066N) obj).mo6171l(c21560o);
        if (objMo6171l != enumC18475a) {
            c21550e2 = this;
            c21550e3 = c21550e;
            obj2 = objMo6171l;
            c21550e3.m28253k((MediaRemoteMessageProtobuf) obj2);
            return Unit.f64582a;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m28255m(AbstractC18775c abstractC18775c) {
        C21561p c21561p;
        Object obj;
        C21550e c21550e;
        C21550e c21550e2;
        Exception e10;
        C21550e c21550e3;
        if (abstractC18775c instanceof C21561p) {
            c21561p = (C21561p) abstractC18775c;
            int i10 = c21561p.f69977e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21561p.f69977e = i10 - Integer.MIN_VALUE;
            } else {
                c21561p = new C21561p(this, abstractC18775c);
            }
        } else {
            c21561p = new C21561p(this, abstractC18775c);
        }
        Object obj2 = c21561p.f69975c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21561p.f69977e;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29454m = C23137e.m29454m(CommandProtobuf.CommandProtobuf_Play, CommandOptionsProtobuf.newBuilder().build());
                C23138f c23138f = this.f69917e;
                c21561p.f69973a = this;
                c21561p.f69974b = this;
                c21561p.f69977e = 1;
                Object objM29460e = c23138f.m29460e(mediaRemoteMessageProtobufM29454m, c21561p);
                if (objM29460e != enumC18475a) {
                    obj = objM29460e;
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e11) {
                c21550e2 = this;
                e10 = e11;
                c21550e2.f69914b.m10412b(e10);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c21550e3 = c21561p.f69974b;
                c21550e2 = c21561p.f69973a;
                try {
                    C8541r.m11034b(obj2);
                    c21550e3.m28253k((MediaRemoteMessageProtobuf) obj2);
                } catch (Exception e12) {
                    e10 = e12;
                    c21550e2.f69914b.m10412b(e10);
                }
                return Unit.f64582a;
            }
            C21550e c21550e4 = c21561p.f69974b;
            C21550e c21550e5 = c21561p.f69973a;
            try {
                C8541r.m11034b(obj2);
                c21550e = c21550e4;
                this = c21550e5;
                obj = obj2;
            } catch (Exception e13) {
                e10 = e13;
                c21550e2 = c21550e5;
                c21550e2.f69914b.m10412b(e10);
            }
        }
        c21561p.f69973a = this;
        c21561p.f69974b = c21550e;
        c21561p.f69977e = 2;
        Object objMo6171l = ((InterfaceC4066N) obj).mo6171l(c21561p);
        if (objMo6171l != enumC18475a) {
            c21550e2 = this;
            c21550e3 = c21550e;
            obj2 = objMo6171l;
            c21550e3.m28253k((MediaRemoteMessageProtobuf) obj2);
            return Unit.f64582a;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m28256n(AbstractC18775c abstractC18775c) {
        C21562q c21562q;
        Object obj;
        C21550e c21550e;
        C21550e c21550e2;
        Exception e10;
        C21550e c21550e3;
        if (abstractC18775c instanceof C21562q) {
            c21562q = (C21562q) abstractC18775c;
            int i10 = c21562q.f69982e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21562q.f69982e = i10 - Integer.MIN_VALUE;
            } else {
                c21562q = new C21562q(this, abstractC18775c);
            }
        } else {
            c21562q = new C21562q(this, abstractC18775c);
        }
        Object obj2 = c21562q.f69980c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21562q.f69982e;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29454m = C23137e.m29454m(CommandProtobuf.CommandProtobuf_PreviousTrack, CommandOptionsProtobuf.newBuilder().build());
                C23138f c23138f = this.f69917e;
                c21562q.f69978a = this;
                c21562q.f69979b = this;
                c21562q.f69982e = 1;
                Object objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29454m, c23138f, c21562q);
                if (objM2928n != enumC18475a) {
                    obj = objM2928n;
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e11) {
                c21550e2 = this;
                e10 = e11;
                c21550e2.f69914b.m10412b(e10);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c21550e3 = c21562q.f69979b;
                c21550e2 = c21562q.f69978a;
                try {
                    C8541r.m11034b(obj2);
                    c21550e3.m28253k((MediaRemoteMessageProtobuf) obj2);
                } catch (Exception e12) {
                    e10 = e12;
                    c21550e2.f69914b.m10412b(e10);
                }
                return Unit.f64582a;
            }
            C21550e c21550e4 = c21562q.f69979b;
            C21550e c21550e5 = c21562q.f69978a;
            try {
                C8541r.m11034b(obj2);
                c21550e = c21550e4;
                this = c21550e5;
                obj = obj2;
            } catch (Exception e13) {
                e10 = e13;
                c21550e2 = c21550e5;
                c21550e2.f69914b.m10412b(e10);
            }
        }
        c21562q.f69978a = this;
        c21562q.f69979b = c21550e;
        c21562q.f69982e = 2;
        Object objMo6171l = ((InterfaceC4066N) obj).mo6171l(c21562q);
        if (objMo6171l != enumC18475a) {
            c21550e2 = this;
            c21550e3 = c21550e;
            obj2 = objMo6171l;
            c21550e3.m28253k((MediaRemoteMessageProtobuf) obj2);
            return Unit.f64582a;
        }
        return enumC18475a;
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
    /* JADX INFO: renamed from: o */
    public final Object m28257o(String contentItemId, AbstractC18775c abstractC18775c) {
        C21563r c21563r;
        C21550e c21550e;
        C21550e c21550e2;
        if (abstractC18775c instanceof C21563r) {
            c21563r = (C21563r) abstractC18775c;
            int i10 = c21563r.f69987e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21563r.f69987e = i10 - Integer.MIN_VALUE;
            } else {
                c21563r = new C21563r(this, abstractC18775c);
            }
        } else {
            c21563r = new C21563r(this, abstractC18775c);
        }
        Object objM2928n = c21563r.f69985c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21563r.f69987e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C21550e c21550e3 = c21563r.f69984b;
                    C21550e c21550e4 = c21563r.f69983a;
                    C8541r.m11034b(objM2928n);
                    c21550e = c21550e3;
                    this = c21550e4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c21550e2 = c21563r.f69984b;
                    C21550e c21550e5 = c21563r.f69983a;
                    C8541r.m11034b(objM2928n);
                    contentItemId = c21550e5;
                }
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            C8541r.m11034b(objM2928n);
            try {
                C19981l.m26525g(contentItemId, "contentItemId");
                CommandOptionsProtobufKt.Dsl.Companion companion = CommandOptionsProtobufKt.Dsl.INSTANCE;
                CommandOptionsProtobuf.Builder builderNewBuilder = CommandOptionsProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
                CommandOptionsProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setContentItemID(contentItemId);
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29454m = C23137e.m29454m(CommandProtobuf.CommandProtobuf_RemoveFromPlaybackQueue, dsl_create._build());
                C23138f c23138f = this.f69917e;
                c21563r.f69983a = this;
                c21563r.f69984b = this;
                c21563r.f69987e = 1;
                objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29454m, c23138f, c21563r);
                if (objM2928n != enumC18475a) {
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e10) {
                contentItemId = this;
                e = e10;
                contentItemId.f69914b.m10412b(e);
            }
            c21563r.f69983a = this;
            c21563r.f69984b = c21550e;
            c21563r.f69987e = 2;
            objM2928n = ((InterfaceC4066N) objM2928n).mo6171l(c21563r);
            if (objM2928n != enumC18475a) {
                C21550e c21550e6 = c21550e;
                contentItemId = this;
                c21550e2 = c21550e6;
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            return enumC18475a;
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
    /* JADX INFO: renamed from: p */
    public final Object m28258p(String str, Container.ContainerType containerType, ArrayList arrayList, String str2, AbstractC18775c abstractC18775c) {
        C21564s c21564s;
        ?? r10;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r14;
        ?? r15;
        Object objMo6171l;
        ?? r16;
        ?? r17;
        ?? r18;
        ?? r19;
        ?? r20;
        ?? r21;
        Object objMo6171l2;
        ?? r22;
        ?? r23;
        ?? r24;
        ?? r25;
        ?? r26;
        ?? r27 = this;
        if (abstractC18775c instanceof C21564s) {
            c21564s = (C21564s) abstractC18775c;
            int i10 = c21564s.f69993f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21564s.f69993f = i10 - Integer.MIN_VALUE;
            } else {
                c21564s = new C21564s(r27, abstractC18775c);
            }
        } else {
            c21564s = new C21564s(r27, abstractC18775c);
        }
        ?? r28 = c21564s.f69991d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21564s.f69993f;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(r28);
                    Objects.toString(containerType);
                    Objects.toString(arrayList);
                    C7954e c7954e = r27.f69915c;
                    C23138f c23138f = r27.f69917e;
                    if (str == null || !C1732w.m2973E(str, "ra.", false)) {
                        boolean z10 = r27.f69920h;
                        C21546a c21546a = c23138f.f77246j;
                        MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29451j = C23137e.m29451j(containerType, arrayList, z10, str2, c21546a != null ? c21546a.f69885d : null, ((Boolean) c7954e.invoke()).booleanValue(), Boolean.valueOf(r27.f69921i));
                        c21564s.f69988a = r27;
                        c21564s.f69989b = r27;
                        c21564s.f69990c = r27;
                        c21564s.f69993f = 3;
                        Object objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29451j, c23138f, c21564s);
                        if (objM2928n != enumC18475a) {
                            ?? r29 = r27;
                            r10 = objM2928n;
                            r11 = r29;
                            r21 = r29;
                            r20 = r27;
                            c21564s.f69988a = r20;
                            c21564s.f69989b = r11;
                            c21564s.f69990c = r21;
                            c21564s.f69993f = 4;
                            objMo6171l2 = ((InterfaceC4066N) r10).mo6171l(c21564s);
                            r28 = r11;
                            if (objMo6171l2 != enumC18475a) {
                                r22 = r20;
                                r23 = r11;
                                r24 = objMo6171l2;
                                r26 = r21;
                                r26.m28253k((MediaRemoteMessageProtobuf) r24);
                                r27 = r23;
                                r25 = r22;
                                r25.f69921i = false;
                            }
                        }
                    } else {
                        boolean z11 = r27.f69920h;
                        C21546a c21546a2 = c23138f.f77246j;
                        MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29452k = C23137e.m29452k(str, z11, c21546a2 != null ? c21546a2.f69885d : null, ((Boolean) c7954e.invoke()).booleanValue());
                        c21564s.f69988a = r27;
                        c21564s.f69989b = r27;
                        c21564s.f69990c = r27;
                        c21564s.f69993f = 1;
                        Object objM2928n2 = C1715f.m2928n(mediaRemoteMessageProtobufM29452k, c23138f, c21564s);
                        if (objM2928n2 != enumC18475a) {
                            ?? r30 = r27;
                            r12 = objM2928n2;
                            r13 = r30;
                            r15 = r30;
                            r14 = r27;
                            c21564s.f69988a = r14;
                            c21564s.f69989b = r13;
                            c21564s.f69990c = r15;
                            c21564s.f69993f = 2;
                            objMo6171l = ((InterfaceC4066N) r12).mo6171l(c21564s);
                            r28 = r13;
                            if (objMo6171l != enumC18475a) {
                                r16 = r14;
                                r17 = r13;
                                r18 = objMo6171l;
                                r19 = r15;
                                r19.m28253k((MediaRemoteMessageProtobuf) r18);
                                r27 = r17;
                                r25 = r16;
                                r25.f69921i = false;
                            }
                        }
                    }
                    return enumC18475a;
                }
                if (i11 == 1) {
                    C21550e c21550e = c21564s.f69990c;
                    C21550e c21550e2 = c21564s.f69989b;
                    C21550e c21550e3 = c21564s.f69988a;
                    C8541r.m11034b(r28);
                    r13 = c21550e2;
                    r14 = c21550e3;
                    r12 = r28;
                    r15 = c21550e;
                    c21564s.f69988a = r14;
                    c21564s.f69989b = r13;
                    c21564s.f69990c = r15;
                    c21564s.f69993f = 2;
                    objMo6171l = ((InterfaceC4066N) r12).mo6171l(c21564s);
                    r28 = r13;
                    if (objMo6171l != enumC18475a) {
                        r16 = r14;
                        r17 = r13;
                        r18 = objMo6171l;
                        r19 = r15;
                    }
                    return enumC18475a;
                }
                if (i11 != 2) {
                    if (i11 == 3) {
                        C21550e c21550e4 = c21564s.f69990c;
                        C21550e c21550e5 = c21564s.f69989b;
                        C21550e c21550e6 = c21564s.f69988a;
                        C8541r.m11034b(r28);
                        r11 = c21550e5;
                        r20 = c21550e6;
                        r10 = r28;
                        r21 = c21550e4;
                        c21564s.f69988a = r20;
                        c21564s.f69989b = r11;
                        c21564s.f69990c = r21;
                        c21564s.f69993f = 4;
                        objMo6171l2 = ((InterfaceC4066N) r10).mo6171l(c21564s);
                        r28 = r11;
                        if (objMo6171l2 != enumC18475a) {
                            r22 = r20;
                            r23 = r11;
                            r24 = objMo6171l2;
                            r26 = r21;
                        }
                        return enumC18475a;
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C21550e c21550e7 = c21564s.f69990c;
                    C21550e c21550e8 = c21564s.f69989b;
                    C21550e c21550e9 = c21564s.f69988a;
                    C8541r.m11034b(r28);
                    r26 = c21550e7;
                    r23 = c21550e8;
                    r24 = r28;
                    r22 = c21550e9;
                    r26.m28253k((MediaRemoteMessageProtobuf) r24);
                    r27 = r23;
                    r25 = r22;
                    r25.f69921i = false;
                } else {
                    C21550e c21550e10 = c21564s.f69990c;
                    C21550e c21550e11 = c21564s.f69989b;
                    C21550e c21550e12 = c21564s.f69988a;
                    C8541r.m11034b(r28);
                    r19 = c21550e10;
                    r17 = c21550e11;
                    r18 = r28;
                    r16 = c21550e12;
                }
                r19.m28253k((MediaRemoteMessageProtobuf) r18);
                r27 = r17;
                r25 = r16;
                r25.f69921i = false;
            } catch (Exception e10) {
                e = e10;
                r27.f69914b.m10412b(e);
            }
        } catch (Exception e11) {
            e = e11;
            r27 = r28;
            r27.f69914b.m10412b(e);
        }
        return Unit.f64582a;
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
    /* JADX INFO: renamed from: q */
    public final Object m28259q(double d10, AbstractC18775c abstractC18775c) {
        C21565t c21565t;
        C21550e c21550e;
        C21550e c21550e2;
        if (abstractC18775c instanceof C21565t) {
            c21565t = (C21565t) abstractC18775c;
            int i10 = c21565t.f69998e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21565t.f69998e = i10 - Integer.MIN_VALUE;
            } else {
                c21565t = new C21565t(this, abstractC18775c);
            }
        } else {
            c21565t = new C21565t(this, abstractC18775c);
        }
        Object objM2928n = c21565t.f69996c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21565t.f69998e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C21550e c21550e3 = c21565t.f69995b;
                    C21550e c21550e4 = c21565t.f69994a;
                    C8541r.m11034b(objM2928n);
                    c21550e = c21550e3;
                    this = c21550e4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c21550e2 = c21565t.f69995b;
                    C21550e c21550e5 = c21565t.f69994a;
                    C8541r.m11034b(objM2928n);
                    d10 = c21550e5;
                }
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            C8541r.m11034b(objM2928n);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29449h = C23137e.m29449h(d10);
                C23138f c23138f = this.f69917e;
                c21565t.f69994a = this;
                c21565t.f69995b = this;
                c21565t.f69998e = 1;
                objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29449h, c23138f, c21565t);
                if (objM2928n != enumC18475a) {
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e10) {
                d10 = this;
                e = e10;
                d10.f69914b.m10412b(e);
            }
            c21565t.f69994a = this;
            c21565t.f69995b = c21550e;
            c21565t.f69998e = 2;
            objM2928n = ((InterfaceC4066N) objM2928n).mo6171l(c21565t);
            if (objM2928n != enumC18475a) {
                C21550e c21550e6 = c21550e;
                d10 = this;
                c21550e2 = c21550e6;
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            return enumC18475a;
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
    /* JADX INFO: renamed from: r */
    public final Object m28260r(float f10, AbstractC18775c abstractC18775c) {
        C21566u c21566u;
        C21550e c21550e;
        C21550e c21550e2;
        if (abstractC18775c instanceof C21566u) {
            c21566u = (C21566u) abstractC18775c;
            int i10 = c21566u.f70003e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21566u.f70003e = i10 - Integer.MIN_VALUE;
            } else {
                c21566u = new C21566u(this, abstractC18775c);
            }
        } else {
            c21566u = new C21566u(this, abstractC18775c);
        }
        Object objM2928n = c21566u.f70001c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21566u.f70003e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C21550e c21550e3 = c21566u.f70000b;
                    C21550e c21550e4 = c21566u.f69999a;
                    C8541r.m11034b(objM2928n);
                    c21550e = c21550e3;
                    this = c21550e4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c21550e2 = c21566u.f70000b;
                    C21550e c21550e5 = c21566u.f69999a;
                    C8541r.m11034b(objM2928n);
                    f10 = c21550e5;
                }
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            C8541r.m11034b(objM2928n);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29453l = C23137e.m29453l(f10);
                C23138f c23138f = this.f69917e;
                c21566u.f69999a = this;
                c21566u.f70000b = this;
                c21566u.f70003e = 1;
                objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29453l, c23138f, c21566u);
                if (objM2928n != enumC18475a) {
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e10) {
                f10 = this;
                e = e10;
                f10.f69914b.m10412b(e);
            }
            c21566u.f69999a = this;
            c21566u.f70000b = c21550e;
            c21566u.f70003e = 2;
            objM2928n = ((InterfaceC4066N) objM2928n).mo6171l(c21566u);
            if (objM2928n != enumC18475a) {
                C21550e c21550e6 = c21550e;
                f10 = this;
                c21550e2 = c21550e6;
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            return enumC18475a;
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
    /* JADX INFO: renamed from: s */
    public final Object m28261s(String str, AbstractC18775c abstractC18775c) {
        C21567v c21567v;
        C21550e c21550e;
        C21550e c21550e2;
        if (abstractC18775c instanceof C21567v) {
            c21567v = (C21567v) abstractC18775c;
            int i10 = c21567v.f70008e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21567v.f70008e = i10 - Integer.MIN_VALUE;
            } else {
                c21567v = new C21567v(this, abstractC18775c);
            }
        } else {
            c21567v = new C21567v(this, abstractC18775c);
        }
        Object objM2928n = c21567v.f70006c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21567v.f70008e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C21550e c21550e3 = c21567v.f70005b;
                    C21550e c21550e4 = c21567v.f70004a;
                    C8541r.m11034b(objM2928n);
                    c21550e = c21550e3;
                    this = c21550e4;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c21550e2 = c21567v.f70005b;
                    C21550e c21550e5 = c21567v.f70004a;
                    C8541r.m11034b(objM2928n);
                    str = c21550e5;
                }
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            C8541r.m11034b(objM2928n);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29448g = C23137e.m29448g(str);
                C23138f c23138f = this.f69917e;
                c21567v.f70004a = this;
                c21567v.f70005b = this;
                c21567v.f70008e = 1;
                objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29448g, c23138f, c21567v);
                if (objM2928n != enumC18475a) {
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e10) {
                str = this;
                e = e10;
                str.f69914b.m10412b(e);
            }
            c21567v.f70004a = this;
            c21567v.f70005b = c21550e;
            c21567v.f70008e = 2;
            objM2928n = ((InterfaceC4066N) objM2928n).mo6171l(c21567v);
            if (objM2928n != enumC18475a) {
                C21550e c21550e6 = c21550e;
                str = this;
                c21550e2 = c21550e6;
                c21550e2.m28253k((MediaRemoteMessageProtobuf) objM2928n);
                return Unit.f64582a;
            }
            return enumC18475a;
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m28262t(AbstractC18775c abstractC18775c) {
        C21568w c21568w;
        Object obj;
        C21550e c21550e;
        C21550e c21550e2;
        Exception e10;
        C21550e c21550e3;
        if (abstractC18775c instanceof C21568w) {
            c21568w = (C21568w) abstractC18775c;
            int i10 = c21568w.f70013e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21568w.f70013e = i10 - Integer.MIN_VALUE;
            } else {
                c21568w = new C21568w(this, abstractC18775c);
            }
        } else {
            c21568w = new C21568w(this, abstractC18775c);
        }
        Object obj2 = c21568w.f70011c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21568w.f70013e;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            try {
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29454m = C23137e.m29454m(CommandProtobuf.CommandProtobuf_Stop, CommandOptionsProtobuf.newBuilder().build());
                C23138f c23138f = this.f69917e;
                c21568w.f70009a = this;
                c21568w.f70010b = this;
                c21568w.f70013e = 1;
                Object objM2928n = C1715f.m2928n(mediaRemoteMessageProtobufM29454m, c23138f, c21568w);
                if (objM2928n != enumC18475a) {
                    obj = objM2928n;
                    c21550e = this;
                }
                return enumC18475a;
            } catch (Exception e11) {
                c21550e2 = this;
                e10 = e11;
                c21550e2.f69914b.m10412b(e10);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c21550e3 = c21568w.f70010b;
                c21550e2 = c21568w.f70009a;
                try {
                    C8541r.m11034b(obj2);
                    c21550e3.m28253k((MediaRemoteMessageProtobuf) obj2);
                } catch (Exception e12) {
                    e10 = e12;
                    c21550e2.f69914b.m10412b(e10);
                }
                return Unit.f64582a;
            }
            C21550e c21550e4 = c21568w.f70010b;
            C21550e c21550e5 = c21568w.f70009a;
            try {
                C8541r.m11034b(obj2);
                c21550e = c21550e4;
                this = c21550e5;
                obj = obj2;
            } catch (Exception e13) {
                e10 = e13;
                c21550e2 = c21550e5;
                c21550e2.f69914b.m10412b(e10);
            }
        }
        c21568w.f70009a = this;
        c21568w.f70010b = c21550e;
        c21568w.f70013e = 2;
        Object objMo6171l = ((InterfaceC4066N) obj).mo6171l(c21568w);
        if (objMo6171l != enumC18475a) {
            c21550e2 = this;
            c21550e3 = c21550e;
            obj2 = objMo6171l;
            c21550e3.m28253k((MediaRemoteMessageProtobuf) obj2);
            return Unit.f64582a;
        }
        return enumC18475a;
    }
}
