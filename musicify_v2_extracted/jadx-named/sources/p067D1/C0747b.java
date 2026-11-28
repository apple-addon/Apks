package p067D1;

import android.graphics.Typeface;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p053C9.C0584G;
import p096E8.C1033d;
import p371Re.InterfaceC5193Q;
import p436Uj.C6866A;
import p660gk.C18823r;
import p815p9.C21535b;
import p950x9.C25000a2;

/* JADX INFO: renamed from: D1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0747b implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2494a;

    public /* synthetic */ C0747b(int i10) {
        this.f2494a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final C0764s m1359b(Typeface typeface) {
        return new C0764s(new C1033d(typeface));
    }

    /* JADX INFO: renamed from: c */
    public static final void m1360c(int i10, StringBuilder sb2) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("?");
            if (i11 < i10 - 1) {
                sb2.append(",");
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final C21535b m1361d(MediaEntity mediaEntity, int i10, Long l, Meta meta, Map urlQueryParams) {
        String parentId;
        long jM1147e;
        C19981l.m26525g(urlQueryParams, "urlQueryParams");
        try {
            C21535b c21535b = new C21535b();
            String id2 = mediaEntity.getId();
            C19981l.m26522d(id2);
            c21535b.f69853a = id2;
            String type = mediaEntity.getType();
            C19981l.m26522d(type);
            c21535b.f69854b = type;
            Recommendation recommendation = mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null;
            if (recommendation == null || (parentId = recommendation.getParentId()) == null) {
                parentId = "";
            }
            c21535b.f69855c = parentId;
            c21535b.f69856d = i10;
            c21535b.f69857e = urlQueryParams.hashCode();
            Recommendation recommendation2 = (Recommendation) mediaEntity;
            Attributes attributes = recommendation2.getAttributes();
            String nextUpdateDate = attributes != null ? attributes.getNextUpdateDate() : null;
            if (nextUpdateDate != null) {
                try {
                    long time = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'").parse(nextUpdateDate).getTime() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                    recommendation2.getId();
                    C0584G.m1147e();
                    jM1147e = time - C0584G.m1147e();
                } catch (ParseException e10) {
                    e10.getMessage();
                    jM1147e = 60;
                }
            } else {
                jM1147e = 60;
            }
            c21535b.f69858f = Long.valueOf(jM1147e + C0584G.m1147e());
            c21535b.f69859g = Long.valueOf((l != null ? l.longValue() : 60L) + C0584G.m1147e());
            C18823r c18823r = C25000a2.f85223a;
            c18823r.getClass();
            c21535b.f69860h = c18823r.m25053d(C10375a.m14870b(Meta.INSTANCE.serializer()), meta);
            String strM31161d = C25000a2.m31161d(mediaEntity);
            c21535b.f69861i = strM31161d;
            c21535b.f69862j = Integer.valueOf(strM31161d.length());
            if (c21535b.f69853a == null) {
                C19981l.m26531m("id");
                throw null;
            }
            if (c21535b.f69854b != null) {
                return c21535b;
            }
            C19981l.m26531m("type");
            throw null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f2494a) {
            case 1:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20945q();
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20928h0());
        }
    }

    public C0747b(C6866A c6866a) {
        this.f2494a = 3;
    }
}
