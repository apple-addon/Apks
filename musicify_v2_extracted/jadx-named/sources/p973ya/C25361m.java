package p973ya;

import ai.C8543t;
import ai.C8544u;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import bi.C10083v;
import com.airbnb.epoxy.InterfaceC10405X;
import com.apple.android.music.C10550C1;
import com.apple.android.music.C10592S0;
import com.apple.android.music.C10594T0;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C15588t0;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p201J9.InterfaceC2854a;
import p448Va.C7076r;
import p733ka.C19876d;
import p803oi.InterfaceC21233l;
import p829q8.C21996H7;
import p829q8.C22245W2;

/* JADX INFO: renamed from: ya.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C25361m implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25368t f87049a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f87050b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11950t0 f87051c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map f87052d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f87053e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f87054f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f87055g;

    public /* synthetic */ C25361m(C25368t c25368t, MediaEntity mediaEntity, C11950t0 c11950t0, Map map, String str, int i10, boolean z10) {
        this.f87049a = c25368t;
        this.f87050b = mediaEntity;
        this.f87051c = c11950t0;
        this.f87052d = map;
        this.f87053e = str;
        this.f87054f = i10;
        this.f87055g = z10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean zBooleanValue;
        String artistName;
        InterfaceC2854a interfaceC2854a;
        Long durationInMillis;
        int iM28649N;
        InterfaceC10405X accumulator = (InterfaceC10405X) obj;
        C19981l.m26525g(accumulator, "$this$accumulator");
        C25368t c25368t = this.f87049a;
        boolean z10 = c25368t.f87076k;
        MediaEntity mediaEntity = this.f87050b;
        C11950t0 viewCtrl = this.f87051c;
        Map<String, ? extends List<C15588t0<String, SocialProfile>>> map = this.f87052d;
        String str = this.f87053e;
        if (z10) {
            int contentType = mediaEntity.getContentType();
            C22245W2 c22245w2 = c25368t.f87041c;
            int i10 = this.f87054f;
            if (contentType == 9) {
                List<C8544u<String, String, String>> listM10232b = c25368t.f87039a.m10232b(mediaEntity, map);
                MutableLiveData mutableLiveData = new MutableLiveData();
                String imageUrl = mediaEntity.getImageUrl();
                if (imageUrl != null) {
                    mutableLiveData.setValue(new String[]{imageUrl});
                }
                CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                C10592S0 c10592s0 = new C10592S0();
                c10592s0.m14988p(c25368t.m31387a(mediaEntity));
                String artworkBGColor = mediaEntity.getArtworkBGColor();
                c10592s0.m14991t();
                c10592s0.f39345M = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                c10592s0.m14991t();
                c10592s0.f39355b0 = numValueOf;
                EnumC12444i0 enumC12444i0 = EnumC12444i0.SQUARE;
                c10592s0.m14991t();
                c10592s0.f39347T = enumC12444i0;
                c10592s0.m14991t();
                c10592s0.f39361y = mutableLiveData;
                Integer numValueOf2 = Integer.valueOf(c22245w2.mo16509b(mediaEntity.toCollectionItemView(null)));
                c10592s0.m14991t();
                c10592s0.f39346Q = numValueOf2;
                String strM15592a = UtilsKt.m15592a(mediaEntity);
                c10592s0.m14991t();
                c10592s0.f39343H = strM15592a;
                boolean z11 = mediaEntity.getUniversalCloudLibraryId() != null;
                c10592s0.m14991t();
                c10592s0.f39344L = z11;
                String strM31389c = c25368t.m31389c(collectionItemView$default);
                c10592s0.m14991t();
                c10592s0.f39348U = strM31389c;
                String strM31389c2 = c25368t.m31389c(collectionItemView$default);
                Context context = c25368t.f87075j;
                if (strM31389c2 == null || strM31389c2.length() == 0) {
                    iM28649N = 8;
                } else {
                    iM28649N = C19981l.m26521c(c25368t.f87045g, "MORE_TO_HEAR") ? 0 : C21996H7.m28649N(context, collectionItemView$default);
                }
                Integer numValueOf3 = Integer.valueOf(iM28649N);
                c10592s0.m14991t();
                c10592s0.f39349V = numValueOf3;
                String title = mediaEntity.getTitle();
                c10592s0.m14991t();
                c10592s0.f39350W = title;
                boolean zIsExplicit = mediaEntity.isExplicit();
                c10592s0.m14991t();
                c10592s0.f39356c0 = zIsExplicit;
                String strM28650O = C21996H7.m28650O(collectionItemView$default);
                c10592s0.m14991t();
                c10592s0.f39351X = strM28650O;
                Integer numValueOf4 = Integer.valueOf(C21996H7.m28647L(collectionItemView$default));
                c10592s0.m14991t();
                c10592s0.f39352Y = numValueOf4;
                String string = context.getString(R.string.station_provider_from, C22245W2.m28822B(collectionItemView$default));
                c10592s0.m14991t();
                c10592s0.f39353Z = string;
                Integer numValueOf5 = Integer.valueOf(C21996H7.m28646K(collectionItemView$default));
                c10592s0.m14991t();
                c10592s0.f39354a0 = numValueOf5;
                c10592s0.m14991t();
                c10592s0.f39357d0 = listM10232b;
                c10592s0.m14991t();
                c10592s0.f39360x = i10;
                C25362n c25362n = new C25362n(viewCtrl, mediaEntity, str, c25368t);
                c10592s0.m14991t();
                c10592s0.f39358k = c25362n;
                C25363o c25363o = new C25363o(c25368t, mediaEntity);
                c10592s0.m14991t();
                c10592s0.f39359l = c25363o;
                accumulator.add(c10592s0);
                zBooleanValue = true;
            } else {
                if (mediaEntity.getContentType() == 1) {
                    C12357a.f44236a.getClass();
                    int iM16313i = C12357a.m16313i(mediaEntity);
                    String str2 = "";
                    if (c25368t.f87077l) {
                        C8543t c8543t = C19876d.f64268a;
                        artistName = C19876d.a.m26343k(mediaEntity);
                    } else {
                        C8543t c8543t2 = C19876d.f64268a;
                        Attributes attributes = mediaEntity.getAttributes();
                        if (attributes == null || (artistName = attributes.getArtistName()) == null) {
                            artistName = "";
                        }
                    }
                    C10594T0 c10594t0 = new C10594T0();
                    c10594t0.m14988p(c25368t.m31387a(mediaEntity));
                    String title2 = mediaEntity.getTitle();
                    c10594t0.m14991t();
                    c10594t0.f39379y = title2;
                    boolean zIsExplicit2 = mediaEntity.isExplicit();
                    c10594t0.m14991t();
                    c10594t0.f39373Y = zIsExplicit2;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity);
                    c10594t0.m14991t();
                    c10594t0.f39374Z = zM15436g;
                    c10594t0.m14991t();
                    c10594t0.f39365L = artistName;
                    String imageUrl2 = mediaEntity.getImageUrl();
                    c10594t0.m14991t();
                    c10594t0.f39377l = imageUrl2;
                    String artworkBGColor2 = mediaEntity.getArtworkBGColor();
                    c10594t0.m14991t();
                    c10594t0.f39378x = artworkBGColor2;
                    int contentType2 = mediaEntity.getContentType();
                    c10594t0.m14991t();
                    c10594t0.f39366M = contentType2;
                    Long persistentId = mediaEntity.getPersistentId();
                    long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                    c10594t0.m14991t();
                    c10594t0.f39369U = jLongValue;
                    c10594t0.m14991t();
                    c10594t0.f39368T = iM16313i;
                    float imageAspectRatio = mediaEntity.getImageAspectRatio();
                    c10594t0.m14991t();
                    c10594t0.f39367Q = imageAspectRatio;
                    Integer numValueOf6 = Integer.valueOf(i10);
                    c10594t0.m14991t();
                    c10594t0.f39364H = numValueOf6;
                    Boolean boolValueOf = Boolean.valueOf(C10083v.m14436T(c25368t.f87079n, mediaEntity.getId()) || ((interfaceC2854a = c25368t.f87078m) != null && interfaceC2854a.mo3681f(mediaEntity)));
                    c10594t0.m14991t();
                    c10594t0.f39372X = boolValueOf;
                    Boolean boolValueOf2 = Boolean.valueOf(this.f87055g);
                    c10594t0.m14991t();
                    c10594t0.f39371W = boolValueOf2;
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
                    c10594t0.m14991t();
                    c10594t0.f39370V = str2;
                    boolean zM17279c = c25368t.f87044f.m17279c(mediaEntity);
                    c10594t0.m14991t();
                    c10594t0.f39375a0 = zM17279c;
                    C25366r c25366r = new C25366r(viewCtrl, mediaEntity, str, c25368t);
                    c10594t0.m14991t();
                    c10594t0.f39376k = c25366r;
                    accumulator.add(c10594t0);
                } else if (mediaEntity.getContentType() == 37) {
                    C10550C1 c10550c1 = new C10550C1();
                    c10550c1.m14988p(c25368t.m31387a(mediaEntity));
                    String artworkBGColor3 = mediaEntity.getArtworkBGColor();
                    c10550c1.m14991t();
                    c10550c1.f38533x = artworkBGColor3;
                    Integer numValueOf7 = Integer.valueOf(mediaEntity.getContentType());
                    c10550c1.m14991t();
                    c10550c1.f38527Q = numValueOf7;
                    String imageUrl3 = mediaEntity.getImageUrl();
                    c10550c1.m14991t();
                    c10550c1.f38532l = imageUrl3;
                    float imageAspectRatio2 = mediaEntity.getImageAspectRatio();
                    c10550c1.m14991t();
                    c10550c1.f38528T = imageAspectRatio2;
                    Integer numValueOf8 = Integer.valueOf(c22245w2.mo16509b(mediaEntity.toCollectionItemView(null)));
                    c10550c1.m14991t();
                    c10550c1.f38534y = numValueOf8;
                    EnumC12444i0 enumC12444i0M16367a = EnumC12444i0.m16367a(mediaEntity);
                    c10550c1.m14991t();
                    c10550c1.f38524H = enumC12444i0M16367a;
                    String title3 = mediaEntity.getTitle();
                    c10550c1.m14991t();
                    c10550c1.f38525L = title3;
                    String subtitle = mediaEntity.getSubtitle();
                    c10550c1.m14991t();
                    c10550c1.f38526M = subtitle;
                    C25367s c25367s = new C25367s(c25368t, viewCtrl, mediaEntity);
                    c10550c1.m14991t();
                    c10550c1.f38531k = c25367s;
                    accumulator.add(c10550c1);
                } else {
                    C19981l.m26525g(viewCtrl, "viewCtrl");
                    zBooleanValue = ((Boolean) new C7076r(1, mediaEntity, c25368t, viewCtrl, map, str).invoke(accumulator)).booleanValue();
                }
                zBooleanValue = true;
            }
        } else {
            C19981l.m26525g(viewCtrl, "viewCtrl");
            zBooleanValue = ((Boolean) new C7076r(1, mediaEntity, c25368t, viewCtrl, map, str).invoke(accumulator)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
