package p111F2;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.remoteclient.generated.CommandInfoProtobuf;
import com.apple.android.music.remoteclient.generated.CommandProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf;
import com.google.android.gms.internal.measurement.C17249s5;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC17242r5;
import com.google.android.gms.internal.measurement.InterfaceC17277w5;
import hk.C18976I;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1461j;
import p149Gj.C1715f;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p371Re.InterfaceC5193Q;
import p378S0.C5651a;
import p438V0.C6966L;
import p438V0.C6981a0;
import p569bk.InterfaceC10090b;
import p660gk.AbstractC18808c;
import p660gk.C18830y;
import p771n2.C20727a;
import p851ra.C22941a;
import p943x2.C24868L;
import p956xf.C25115b;

/* JADX INFO: renamed from: F2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1236a implements InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f3711b = 0;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3712a;

    public /* synthetic */ C1236a(int i10) {
        this.f3712a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4280i m2150b(InterfaceC4280i interfaceC4280i, float f10, float f11, C6981a0.a aVar) {
        boolean z10;
        int i10;
        if (aVar != null) {
            i10 = 0;
            z10 = true;
        } else {
            z10 = false;
            i10 = 3;
        }
        float f12 = 0;
        return ((C4292f.m6471a(f10, f12) <= 0 || C4292f.m6471a(f11, f12) <= 0) && !z10) ? interfaceC4280i : C6966L.m9336a(interfaceC4280i, new C5651a(f10, f11, i10, aVar, z10));
    }

    /* JADX INFO: renamed from: c */
    public static final void m2151c(View view) {
        C19981l.m26525g(view, "<this>");
        C1461j c1461jM16764l = C13019q.m16764l(new C24868L(view, null));
        while (c1461jM16764l.hasNext()) {
            ArrayList<InterfaceC1237b> arrayList = m2156h((View) c1461jM16764l.next()).f3713a;
            for (int iM14389s = C10076o.m14389s(arrayList); -1 < iM14389s; iM14389s--) {
                arrayList.get(iM14389s).mo2164a();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m2152d(int i10, int i11) {
        return C20727a.m27293i(i10, (Color.alpha(i10) * i11) / 255);
    }

    /* JADX INFO: renamed from: e */
    public static final long m2153e() {
        return Thread.currentThread().getId();
    }

    /* JADX INFO: renamed from: f */
    public static int m2154f(Context context, int i10, int i11) {
        Integer numValueOf;
        TypedValue typedValueM31229a = C25115b.m31229a(context, i10);
        if (typedValueM31229a != null) {
            int i12 = typedValueM31229a.resourceId;
            numValueOf = Integer.valueOf(i12 != 0 ? context.getColor(i12) : typedValueM31229a.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i11;
    }

    /* JADX INFO: renamed from: g */
    public static int m2155g(View view, int i10) {
        Context context = view.getContext();
        TypedValue typedValueM31231c = C25115b.m31231c(i10, view.getContext(), view.getClass().getCanonicalName());
        int i11 = typedValueM31231c.resourceId;
        return i11 != 0 ? context.getColor(i11) : typedValueM31231c.data;
    }

    /* JADX INFO: renamed from: h */
    public static final C1238c m2156h(View view) {
        C1238c c1238c = (C1238c) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (c1238c != null) {
            return c1238c;
        }
        C1238c c1238c2 = new C1238c();
        view.setTag(R.id.pooling_container_listener_holder_tag, c1238c2);
        return c1238c2;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m2157i(int i10) {
        return i10 != 0 && C20727a.m27289e(i10) > 0.5d;
    }

    /* JADX INFO: renamed from: j */
    public static int m2158j(float f10, int i10, int i11) {
        return C20727a.m27291g(C20727a.m27293i(i11, Math.round(Color.alpha(i11) * f10)), i10);
    }

    /* JADX INFO: renamed from: k */
    public static final void m2159k(C22941a c22941a, PlaybackQueueProtobuf msg) {
        C19981l.m26525g(c22941a, "<this>");
        C19981l.m26525g(msg, "msg");
        if (msg.getContentItemCount() > 0) {
            ContentItemProtobuf contentItemProtobuf = msg.getContentItemList().get(0);
            if (contentItemProtobuf.hasMetadata()) {
                ContentItemMetadataProtobuf metadata = contentItemProtobuf.getMetadata();
                C19981l.m26524f(metadata, "getMetadata(...)");
                if (metadata.hasPlaybackRate()) {
                    c22941a.f76617b = metadata.getPlaybackRate();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX INFO: renamed from: l */
    public static final void m2160l(C22941a c22941a, SupportedCommandsProtobuf supportedCommandsProtobuf) {
        QueueEndActionProtobuf queueEndActionProtobuf;
        List<QueueEndActionProtobuf> supportedQueueEndActionsList;
        ShuffleModeProtobuf shuffleMode;
        RepeatModeProtobuf repeatMode;
        C19981l.m26525g(c22941a, "<this>");
        CommandInfoProtobuf commandInfoProtobufM2919e = C1715f.m2919e(supportedCommandsProtobuf, CommandProtobuf.CommandProtobuf_ChangeRepeatMode);
        if (commandInfoProtobufM2919e != null && (repeatMode = commandInfoProtobufM2919e.getRepeatMode()) != null) {
            c22941a.f76618c = repeatMode;
        }
        CommandInfoProtobuf commandInfoProtobufM2919e2 = C1715f.m2919e(supportedCommandsProtobuf, CommandProtobuf.CommandProtobuf_AdvanceShuffleMode);
        if (commandInfoProtobufM2919e2 != null && (shuffleMode = commandInfoProtobufM2919e2.getShuffleMode()) != null) {
            c22941a.f76619d = shuffleMode;
        }
        CommandInfoProtobuf commandInfoProtobufM2919e3 = C1715f.m2919e(supportedCommandsProtobuf, CommandProtobuf.CommandProtobuf_ChangeQueueEndAction);
        if (commandInfoProtobufM2919e3 == null || (supportedQueueEndActionsList = commandInfoProtobufM2919e3.getSupportedQueueEndActionsList()) == null) {
            queueEndActionProtobuf = QueueEndActionProtobuf.None;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : supportedQueueEndActionsList) {
                if (((QueueEndActionProtobuf) obj) == QueueEndActionProtobuf.AutoPlay) {
                    arrayList.add(obj);
                }
            }
            queueEndActionProtobuf = (QueueEndActionProtobuf) C10083v.m14448d0(arrayList);
            if (queueEndActionProtobuf == null) {
                queueEndActionProtobuf = QueueEndActionProtobuf.None;
            }
        }
        C19981l.m26525g(queueEndActionProtobuf, "<set-?>");
        c22941a.f76620e = queueEndActionProtobuf;
    }

    /* JADX INFO: renamed from: m */
    public static final Object m2161m(AbstractC18808c abstractC18808c, String discriminator, C18830y c18830y, InterfaceC10090b interfaceC10090b) {
        C19981l.m26525g(abstractC18808c, "<this>");
        C19981l.m26525g(discriminator, "discriminator");
        return new C18976I(abstractC18808c, c18830y, discriminator, interfaceC10090b.getDescriptor()).mo24453a0(interfaceC10090b);
    }

    /* JADX INFO: renamed from: n */
    public static final long m2162n(double d10) {
        double d11 = (d10 + ((double) 978307200)) * ((double) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        Date date = new Date();
        date.setTime((long) d11);
        return new Date().getTime() - date.getTime();
    }

    /* JADX INFO: renamed from: o */
    public static final long m2163o(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) * Float.intBitsToFloat((int) (j10 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) * Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f3712a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17277w5) C17256t5.f55332b.get()).mo21740i());
            default:
                return Long.valueOf(((InterfaceC17242r5) C17249s5.f55324b.get()).mo21671b());
        }
    }
}
