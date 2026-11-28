package D1;

import C9.G;
import Re.Q;
import android.graphics.Typeface;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Map;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2495a;

    public /* synthetic */ b(int i10) {
        this.f2495a = i10;
    }

    public static final s b(Typeface typeface) {
        return new s(new E8.d(typeface));
    }

    public static final void c(int i10, StringBuilder sb2) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("?");
            if (i11 < i10 - 1) {
                sb2.append(",");
            }
        }
    }

    public static final p319p9.b d(MediaEntity mediaEntity, int i10, Long l, Meta meta, Map urlQueryParams) {
        String parentId;
        long jE;
        kotlin.jvm.internal.l.g(urlQueryParams, "urlQueryParams");
        try {
            p319p9.b bVar = new p319p9.b();
            String id2 = mediaEntity.getId();
            kotlin.jvm.internal.l.d(id2);
            bVar.f68166a = id2;
            String type = mediaEntity.getType();
            kotlin.jvm.internal.l.d(type);
            bVar.f68167b = type;
            Recommendation recommendation = mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null;
            if (recommendation == null || (parentId = recommendation.getParentId()) == null) {
                parentId = "";
            }
            bVar.f68168c = parentId;
            bVar.f68169d = i10;
            bVar.f68170e = urlQueryParams.hashCode();
            Recommendation recommendation2 = (Recommendation) mediaEntity;
            Attributes attributes = recommendation2.getAttributes();
            String nextUpdateDate = attributes != null ? attributes.getNextUpdateDate() : null;
            if (nextUpdateDate != null) {
                try {
                    long time = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'").parse(nextUpdateDate).getTime() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                    recommendation2.getId();
                    G.e();
                    jE = time - G.e();
                } catch (ParseException e10) {
                    e10.getMessage();
                    jE = 60;
                }
            } else {
                jE = 60;
            }
            bVar.f68171f = Long.valueOf(jE + G.e());
            bVar.f68172g = Long.valueOf((l != null ? l.longValue() : 60L) + G.e());
            gk.r rVar = a2.f83369a;
            rVar.getClass();
            bVar.f68173h = rVar.d(p066ck.a.b(Meta.INSTANCE.serializer()), meta);
            String strD = a2.d(mediaEntity);
            bVar.f68174i = strD;
            bVar.f68175j = Integer.valueOf(strD.length());
            if (bVar.f68166a == null) {
                kotlin.jvm.internal.l.m("id");
                throw null;
            }
            if (bVar.f68167b != null) {
                return bVar;
            }
            kotlin.jvm.internal.l.m("type");
            throw null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f2495a) {
            case 1:
                return ((L4) I4.f53457b.get()).q();
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).h0());
        }
    }

    public b(Uj.A a10) {
        this.f2495a = 3;
    }
}
