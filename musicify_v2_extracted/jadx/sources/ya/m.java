package ya;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.X;
import com.apple.android.music.C1;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.S0;
import com.apple.android.music.T0;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C4175t0;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p020ai.u;
import p042bi.v;
import p338q8.H7;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f85157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f85158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f85159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f85160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f85161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f85162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f85163g;

    public /* synthetic */ m(t tVar, MediaEntity mediaEntity, C3492t0 c3492t0, Map map, String str, int i10, boolean z10) {
        this.f85157a = tVar;
        this.f85158b = mediaEntity;
        this.f85159c = c3492t0;
        this.f85160d = map;
        this.f85161e = str;
        this.f85162f = i10;
        this.f85163g = z10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean zBooleanValue;
        String artistName;
        J9.a aVar;
        Long durationInMillis;
        int iN;
        X accumulator = (X) obj;
        kotlin.jvm.internal.l.g(accumulator, "$this$accumulator");
        t tVar = this.f85157a;
        boolean z10 = tVar.f85184k;
        MediaEntity mediaEntity = this.f85158b;
        C3492t0 viewCtrl = this.f85159c;
        Map<String, ? extends List<C4175t0<String, SocialProfile>>> map = this.f85160d;
        String str = this.f85161e;
        if (z10) {
            int contentType = mediaEntity.getContentType();
            W2 w10 = tVar.f85149c;
            int i10 = this.f85162f;
            if (contentType == 9) {
                List<u<String, String, String>> listB = tVar.f85147a.b(mediaEntity, map);
                MutableLiveData mutableLiveData = new MutableLiveData();
                String imageUrl = mediaEntity.getImageUrl();
                if (imageUrl != null) {
                    mutableLiveData.setValue(new String[]{imageUrl});
                }
                CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                S0 s10 = new S0();
                s10.p(tVar.a(mediaEntity));
                String artworkBGColor = mediaEntity.getArtworkBGColor();
                s10.t();
                s10.f38192M = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                s10.t();
                s10.f38202b0 = numValueOf;
                EnumC3607i0 enumC3607i0 = EnumC3607i0.SQUARE;
                s10.t();
                s10.f38194T = enumC3607i0;
                s10.t();
                s10.f38207y = mutableLiveData;
                Integer numValueOf2 = Integer.valueOf(w10.b(mediaEntity.toCollectionItemView(null)));
                s10.t();
                s10.f38193Q = numValueOf2;
                String strA = UtilsKt.a(mediaEntity);
                s10.t();
                s10.f38190H = strA;
                boolean z11 = mediaEntity.getUniversalCloudLibraryId() != null;
                s10.t();
                s10.f38191L = z11;
                String strC = tVar.c(collectionItemView$default);
                s10.t();
                s10.f38195U = strC;
                String strC2 = tVar.c(collectionItemView$default);
                Context context = tVar.f85183j;
                if (strC2 == null || strC2.length() == 0) {
                    iN = 8;
                } else {
                    iN = kotlin.jvm.internal.l.c(tVar.f85153g, "MORE_TO_HEAR") ? 0 : H7.N(context, collectionItemView$default);
                }
                Integer numValueOf3 = Integer.valueOf(iN);
                s10.t();
                s10.f38196V = numValueOf3;
                String title = mediaEntity.getTitle();
                s10.t();
                s10.f38197W = title;
                boolean zIsExplicit = mediaEntity.isExplicit();
                s10.t();
                s10.f38203c0 = zIsExplicit;
                String strO = H7.O(collectionItemView$default);
                s10.t();
                s10.f38198X = strO;
                Integer numValueOf4 = Integer.valueOf(H7.L(collectionItemView$default));
                s10.t();
                s10.f38199Y = numValueOf4;
                String string = context.getString(R.string.station_provider_from, W2.B(collectionItemView$default));
                s10.t();
                s10.f38200Z = string;
                Integer numValueOf5 = Integer.valueOf(H7.K(collectionItemView$default));
                s10.t();
                s10.f38201a0 = numValueOf5;
                s10.t();
                s10.f38204d0 = listB;
                s10.t();
                s10.f38206x = i10;
                n nVar = new n(viewCtrl, mediaEntity, str, tVar);
                s10.t();
                s10.f38205k = nVar;
                o oVar = new o(tVar, mediaEntity);
                s10.t();
                s10.l = oVar;
                accumulator.add(s10);
                zBooleanValue = true;
            } else {
                if (mediaEntity.getContentType() == 1) {
                    com.apple.android.music.download.controller.a.f43025a.getClass();
                    int i11 = com.apple.android.music.download.controller.a.i(mediaEntity);
                    String str2 = "";
                    if (tVar.l) {
                        p020ai.t tVar2 = p223ka.d.f62653a;
                        artistName = ka.d.a.k(mediaEntity);
                    } else {
                        p020ai.t tVar3 = p223ka.d.f62653a;
                        Attributes attributes = mediaEntity.getAttributes();
                        if (attributes == null || (artistName = attributes.getArtistName()) == null) {
                            artistName = "";
                        }
                    }
                    T0 t9 = new T0();
                    t9.p(tVar.a(mediaEntity));
                    String title2 = mediaEntity.getTitle();
                    t9.t();
                    t9.f38223y = title2;
                    boolean zIsExplicit2 = mediaEntity.isExplicit();
                    t9.t();
                    t9.f38218Y = zIsExplicit2;
                    boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                    t9.t();
                    t9.f38219Z = zG;
                    t9.t();
                    t9.f38210L = artistName;
                    String imageUrl2 = mediaEntity.getImageUrl();
                    t9.t();
                    t9.l = imageUrl2;
                    String artworkBGColor2 = mediaEntity.getArtworkBGColor();
                    t9.t();
                    t9.f38222x = artworkBGColor2;
                    int contentType2 = mediaEntity.getContentType();
                    t9.t();
                    t9.f38211M = contentType2;
                    Long persistentId = mediaEntity.getPersistentId();
                    long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                    t9.t();
                    t9.f38214U = jLongValue;
                    t9.t();
                    t9.f38213T = i11;
                    float imageAspectRatio = mediaEntity.getImageAspectRatio();
                    t9.t();
                    t9.f38212Q = imageAspectRatio;
                    Integer numValueOf6 = Integer.valueOf(i10);
                    t9.t();
                    t9.f38209H = numValueOf6;
                    Boolean boolValueOf = Boolean.valueOf(v.T(tVar.f85186n, mediaEntity.getId()) || ((aVar = tVar.f85185m) != null && aVar.f(mediaEntity)));
                    t9.t();
                    t9.f38217X = boolValueOf;
                    Boolean boolValueOf2 = Boolean.valueOf(this.f85163g);
                    t9.t();
                    t9.f38216W = boolValueOf2;
                    Attributes attributes2 = mediaEntity.getAttributes();
                    if (attributes2 != null && (durationInMillis = attributes2.getDurationInMillis()) != null) {
                        long jLongValue2 = durationInMillis.longValue() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                        long j10 = 3600;
                        long j11 = jLongValue2 / j10;
                        long j12 = 60;
                        long j13 = (jLongValue2 % j10) / j12;
                        long j14 = jLongValue2 % j12;
                        str2 = j11 > 0 ? String.format("%d:%2d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j11), Long.valueOf(j13), Long.valueOf(j14)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j13), Long.valueOf(j14)}, 2));
                    }
                    t9.t();
                    t9.f38215V = str2;
                    boolean zC = tVar.f85152f.c(mediaEntity);
                    t9.t();
                    t9.f38220a0 = zC;
                    r rVar = new r(viewCtrl, mediaEntity, str, tVar);
                    t9.t();
                    t9.f38221k = rVar;
                    accumulator.add(t9);
                } else if (mediaEntity.getContentType() == 37) {
                    C1 c10 = new C1();
                    c10.p(tVar.a(mediaEntity));
                    String artworkBGColor3 = mediaEntity.getArtworkBGColor();
                    c10.t();
                    c10.f37932x = artworkBGColor3;
                    Integer numValueOf7 = Integer.valueOf(mediaEntity.getContentType());
                    c10.t();
                    c10.f37927Q = numValueOf7;
                    String imageUrl3 = mediaEntity.getImageUrl();
                    c10.t();
                    c10.l = imageUrl3;
                    float imageAspectRatio2 = mediaEntity.getImageAspectRatio();
                    c10.t();
                    c10.f37928T = imageAspectRatio2;
                    Integer numValueOf8 = Integer.valueOf(w10.b(mediaEntity.toCollectionItemView(null)));
                    c10.t();
                    c10.f37933y = numValueOf8;
                    EnumC3607i0 enumC3607i0A = EnumC3607i0.a(mediaEntity);
                    c10.t();
                    c10.f37924H = enumC3607i0A;
                    String title3 = mediaEntity.getTitle();
                    c10.t();
                    c10.f37925L = title3;
                    String subtitle = mediaEntity.getSubtitle();
                    c10.t();
                    c10.f37926M = subtitle;
                    s sVar = new s(tVar, viewCtrl, mediaEntity);
                    c10.t();
                    c10.f37931k = sVar;
                    accumulator.add(c10);
                } else {
                    kotlin.jvm.internal.l.g(viewCtrl, "viewCtrl");
                    zBooleanValue = ((Boolean) new Va.r(1, mediaEntity, tVar, viewCtrl, map, str).invoke(accumulator)).booleanValue();
                }
                zBooleanValue = true;
            }
        } else {
            kotlin.jvm.internal.l.g(viewCtrl, "viewCtrl");
            zBooleanValue = ((Boolean) new Va.r(1, mediaEntity, tVar, viewCtrl, map, str).invoke(accumulator)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
