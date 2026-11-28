package F2;

import Fj.j;
import O0.i;
import O1.f;
import Re.Q;
import S0.C2105a;
import V0.L;
import V0.a0;
import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.q;
import com.apple.android.music.remoteclient.generated.CommandInfoProtobuf;
import com.apple.android.music.remoteclient.generated.CommandProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf;
import com.google.android.gms.internal.measurement.C4690s5;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.InterfaceC4683r5;
import com.google.android.gms.internal.measurement.InterfaceC4718w5;
import gk.AbstractC5005c;
import gk.y;
import hk.I;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f3701b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3702a;

    public /* synthetic */ a(int i10) {
        this.f3702a = i10;
    }

    public static final i b(i iVar, float f10, float f11, a0.a aVar) {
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
        return ((f.a(f10, f12) <= 0 || f.a(f11, f12) <= 0) && !z10) ? iVar : L.a(iVar, new C2105a(f10, f11, i10, aVar, z10));
    }

    public static final void c(View view) {
        l.g(view, "<this>");
        j jVarL = q.l(new p468x2.L(view, null));
        while (jVarL.hasNext()) {
            ArrayList<b> arrayList = h((View) jVarL.next()).f3703a;
            for (int iS = o.s(arrayList); -1 < iS; iS--) {
                arrayList.get(iS).a();
            }
        }
    }

    public static int d(int i10, int i11) {
        return p272n2.a.i(i10, (Color.alpha(i10) * i11) / 255);
    }

    public static final long e() {
        return Thread.currentThread().getId();
    }

    public static int f(Context context, int i10, int i11) {
        Integer numValueOf;
        TypedValue typedValueA = p480xf.b.a(context, i10);
        if (typedValueA != null) {
            int i12 = typedValueA.resourceId;
            numValueOf = Integer.valueOf(i12 != 0 ? context.getColor(i12) : typedValueA.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i11;
    }

    public static int g(View view, int i10) {
        Context context = view.getContext();
        TypedValue typedValueC = p480xf.b.c(i10, view.getContext(), view.getClass().getCanonicalName());
        int i11 = typedValueC.resourceId;
        return i11 != 0 ? context.getColor(i11) : typedValueC.data;
    }

    public static final c h(View view) {
        c cVar = (c) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        view.setTag(R.id.pooling_container_listener_holder_tag, cVar2);
        return cVar2;
    }

    public static boolean i(int i10) {
        return i10 != 0 && p272n2.a.e(i10) > 0.5d;
    }

    public static int j(float f10, int i10, int i11) {
        return p272n2.a.g(p272n2.a.i(i11, Math.round(Color.alpha(i11) * f10)), i10);
    }

    public static final void k(p360ra.a aVar, PlaybackQueueProtobuf msg) {
        l.g(aVar, "<this>");
        l.g(msg, "msg");
        if (msg.getContentItemCount() > 0) {
            ContentItemProtobuf contentItemProtobuf = msg.getContentItemList().get(0);
            if (contentItemProtobuf.hasMetadata()) {
                ContentItemMetadataProtobuf metadata = contentItemProtobuf.getMetadata();
                l.f(metadata, "getMetadata(...)");
                if (metadata.hasPlaybackRate()) {
                    aVar.f74895b = metadata.getPlaybackRate();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public static final void l(p360ra.a aVar, SupportedCommandsProtobuf supportedCommandsProtobuf) {
        QueueEndActionProtobuf queueEndActionProtobuf;
        List<QueueEndActionProtobuf> supportedQueueEndActionsList;
        ShuffleModeProtobuf shuffleMode;
        RepeatModeProtobuf repeatMode;
        l.g(aVar, "<this>");
        CommandInfoProtobuf commandInfoProtobufE = Gj.f.e(supportedCommandsProtobuf, CommandProtobuf.CommandProtobuf_ChangeRepeatMode);
        if (commandInfoProtobufE != null && (repeatMode = commandInfoProtobufE.getRepeatMode()) != null) {
            aVar.f74896c = repeatMode;
        }
        CommandInfoProtobuf commandInfoProtobufE2 = Gj.f.e(supportedCommandsProtobuf, CommandProtobuf.CommandProtobuf_AdvanceShuffleMode);
        if (commandInfoProtobufE2 != null && (shuffleMode = commandInfoProtobufE2.getShuffleMode()) != null) {
            aVar.f74897d = shuffleMode;
        }
        CommandInfoProtobuf commandInfoProtobufE3 = Gj.f.e(supportedCommandsProtobuf, CommandProtobuf.CommandProtobuf_ChangeQueueEndAction);
        if (commandInfoProtobufE3 == null || (supportedQueueEndActionsList = commandInfoProtobufE3.getSupportedQueueEndActionsList()) == null) {
            queueEndActionProtobuf = QueueEndActionProtobuf.None;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : supportedQueueEndActionsList) {
                if (((QueueEndActionProtobuf) obj) == QueueEndActionProtobuf.AutoPlay) {
                    arrayList.add(obj);
                }
            }
            queueEndActionProtobuf = (QueueEndActionProtobuf) v.d0(arrayList);
            if (queueEndActionProtobuf == null) {
                queueEndActionProtobuf = QueueEndActionProtobuf.None;
            }
        }
        l.g(queueEndActionProtobuf, "<set-?>");
        aVar.f74898e = queueEndActionProtobuf;
    }

    public static final Object m(AbstractC5005c abstractC5005c, String discriminator, y yVar, p044bk.b bVar) {
        l.g(abstractC5005c, "<this>");
        l.g(discriminator, "discriminator");
        return new I(abstractC5005c, yVar, discriminator, bVar.getDescriptor()).a0(bVar);
    }

    public static final long n(double d10) {
        double d11 = (d10 + ((double) 978307200)) * ((double) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        Date date = new Date();
        date.setTime((long) d11);
        return new Date().getTime() - date.getTime();
    }

    public static final long o(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) * Float.intBitsToFloat((int) (j10 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) * Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f3702a) {
            case 3:
                return Boolean.valueOf(((InterfaceC4718w5) C4697t5.f53887b.get()).i());
            default:
                return Long.valueOf(((InterfaceC4683r5) C4690s5.f53879b.get()).b());
        }
    }
}
