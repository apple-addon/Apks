package com.apple.android.music.mediaapi.models.internals;

import ai.C8535l;
import ai.InterfaceC8534k;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17167h0;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18551h;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p134G4.C1505A;
import p195J3.C2446B;
import p293O.C4227l;
import p388Sa.C5815t;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18817l;
import p660gk.C18810e;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18831z;
import p679hi.InterfaceC18961a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\b\u0087\b\u0018\u0000 q2\u00020\u00012\u00020\u0002:\u0004rstqBÍ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u001aBÃ\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0003¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b+\u0010*J\u0012\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b,\u0010 J\u0012\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b-\u0010 J\u0012\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b.\u0010 J\u0012\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b/\u0010 J\u0012\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b0\u0010 J\u0012\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b1\u0010 J\u0018\u00102\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b4\u00103J\u0012\u00105\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0000HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0000HÆ\u0003¢\u0006\u0004\b9\u00108J\u0012\u0010:\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0018\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b<\u00103JÖ\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b?\u0010 J\u0010\u0010@\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b@\u0010(J\u001a\u0010C\u001a\u00020\u00142\b\u0010B\u001a\u0004\u0018\u00010AHÖ\u0003¢\u0006\u0004\bC\u0010DJ'\u0010L\u001a\u00020$2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0001¢\u0006\u0004\bJ\u0010KR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010M\u0012\u0004\bO\u0010P\u001a\u0004\bN\u0010*R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010M\u0012\u0004\bR\u0010P\u001a\u0004\bQ\u0010*R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010S\u0012\u0004\bU\u0010P\u001a\u0004\bT\u0010 R\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010S\u0012\u0004\bW\u0010P\u001a\u0004\bV\u0010 R\"\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010S\u0012\u0004\bY\u0010P\u001a\u0004\bX\u0010 R\"\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010S\u0012\u0004\b[\u0010P\u001a\u0004\bZ\u0010 R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010S\u0012\u0004\b]\u0010P\u001a\u0004\b\\\u0010 R\"\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010S\u0012\u0004\b_\u0010P\u001a\u0004\b^\u0010 R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010`\u001a\u0004\ba\u00103R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010`\u001a\u0004\bb\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010c\u001a\u0004\bd\u00106R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010e\u001a\u0004\bf\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0013\u0010e\u001a\u0004\bg\u00108R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010h\u0012\u0004\bj\u0010P\u001a\u0004\bi\u0010;R(\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010`\u0012\u0004\bl\u0010P\u001a\u0004\bk\u00103R\u001b\u0010p\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010 ¨\u0006u"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "width", "height", "", "url", ArtworkUrlBgColorTypeAdapter.FIELD_NAME_BACKGROUND_COLOR, "textColor1", "textColor2", "textColor3", "textColor4", "", "imageTraits", "textGradient", "Lcom/apple/android/music/mediaapi/models/internals/Gradient;", Display.DECORATION_GRADIENT, "darkFlavor", "lightFlavor", "", "hasP3", "recommendedCropCodes", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)V", "artworkUrl", "(Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;Lfk/k0;)V", "toJSON", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()[Ljava/lang/String;", "component10", "component11", "()Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "component12", "()Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "component13", "component14", "()Ljava/lang/Boolean;", "component15", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Integer;", "getWidth", "getWidth$annotations", "()V", "getHeight", "getHeight$annotations", "Ljava/lang/String;", "getUrl", "getUrl$annotations", "getBgColor", "getBgColor$annotations", "getTextColor1", "getTextColor1$annotations", "getTextColor2", "getTextColor2$annotations", "getTextColor3", "getTextColor3$annotations", "getTextColor4", "getTextColor4$annotations", "[Ljava/lang/String;", "getImageTraits", "getTextGradient", "Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "getGradient", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "getDarkFlavor", "getLightFlavor", "Ljava/lang/Boolean;", "getHasP3", "getHasP3$annotations", "getRecommendedCropCodes", "getRecommendedCropCodes$annotations", "lazyJsonString$delegate", "Lai/k;", "getLazyJsonString", "lazyJsonString", "Companion", "EditorialFlavor", "ImageTrait", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class Artwork implements Serializable, Parcelable {
    private static final InterfaceC10091c<Object>[] $childSerializers;
    private final String bgColor;
    private final Artwork darkFlavor;
    private final Gradient gradient;
    private final Boolean hasP3;
    private final Integer height;
    private final String[] imageTraits;

    /* JADX INFO: renamed from: lazyJsonString$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k lazyJsonString;
    private final Artwork lightFlavor;
    private final String[] recommendedCropCodes;
    private final String textColor1;
    private final String textColor2;
    private final String textColor3;
    private final String textColor4;
    private final String[] textGradient;
    private final String url;
    private final Integer width;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<Artwork> CREATOR = new Creator();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Artwork> serializer() {
            return Artwork$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Creator implements Parcelable.Creator<Artwork> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Artwork createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            Boolean boolValueOf = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String[] strArrCreateStringArray = parcel.createStringArray();
            String[] strArrCreateStringArray2 = parcel.createStringArray();
            Gradient gradientCreateFromParcel = parcel.readInt() == 0 ? null : Gradient.CREATOR.createFromParcel(parcel);
            Artwork artworkCreateFromParcel = parcel.readInt() == 0 ? null : Artwork.CREATOR.createFromParcel(parcel);
            Artwork artworkCreateFromParcel2 = parcel.readInt() == 0 ? null : Artwork.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new Artwork(numValueOf, numValueOf2, string, string2, string3, string4, string5, string6, strArrCreateStringArray, strArrCreateStringArray2, gradientCreateFromParcel, artworkCreateFromParcel, artworkCreateFromParcel2, boolValueOf, parcel.createStringArray());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Artwork[] newArray(int i10) {
            return new Artwork[i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;", "", "title", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "SUPER_HERO_TALL", "SUPER_HERO_WIDE", "SUBSCRIPTION_HERO", "SUBSCRIPTION_COVER", "STORE_FLOWCASE", "EMAIL_FEATURE", "BANNER_UBER", "STATIC_DETAIL_TALL", "STATIC_DETAIL_SQUARE", "VIP_SQUARE", "CENTERED_FULLSCREEN", "BRAND_LOGO", "BACKGROUND_STATIC_1X1", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum EditorialFlavor {
        SUPER_HERO_TALL("superHeroTall"),
        SUPER_HERO_WIDE("superHeroWide"),
        SUBSCRIPTION_HERO(EditorialImageType.SUBSCRIPTION_HERO),
        SUBSCRIPTION_COVER(EditorialImageType.SUBSCRIPTION_COVER),
        STORE_FLOWCASE("storeFlowcase"),
        EMAIL_FEATURE("emailFeature"),
        BANNER_UBER(EditorialImageType.BANNER_UBER),
        STATIC_DETAIL_TALL("staticDetailTall"),
        STATIC_DETAIL_SQUARE("staticDetailSquare"),
        VIP_SQUARE(EditorialImageType.VIP_SQUARE),
        CENTERED_FULLSCREEN(EditorialImageType.CENTERED_FULLSCREEN),
        BRAND_LOGO(EditorialImageType.BRAND_LOGO),
        BACKGROUND_STATIC_1X1("backgroundStatic1x1");

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final String title;

        EditorialFlavor(String str) {
            this.title = str;
        }

        public static InterfaceC18961a<EditorialFlavor> getEntries() {
            return $ENTRIES;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Artwork$ImageTrait;", "", "<init>", "()V", "HAS_TITLE", "", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class ImageTrait {
        public static final String HAS_TITLE = "hasTitle";
        public static final ImageTrait INSTANCE = new ImageTrait();

        private ImageTrait() {
        }
    }

    static {
        C19966H c19966h = C19965G.f64588a;
        InterfaceC23815d interfaceC23815dMo26494b = c19966h.mo26494b(String.class);
        C18566o0 c18566o0 = C18566o0.f59891a;
        $childSerializers = new InterfaceC10091c[]{null, null, null, null, null, null, null, null, new C18554i0(interfaceC23815dMo26494b, c18566o0), new C18554i0(c19966h.mo26494b(String.class), c18566o0), null, null, null, null, new C18554i0(c19966h.mo26494b(String.class), c18566o0)};
    }

    public Artwork() {
        this((Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (String[]) null, (Gradient) null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 32767, (C19976g) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$29(Artwork artwork) {
        AbstractC18817l abstractC18817lM25060b;
        AbstractC18817l abstractC18817lM25060b2;
        AbstractC18817l abstractC18817lM25061c;
        AbstractC18817l abstractC18817lM25061c2;
        AbstractC18817l abstractC18817lM25061c3;
        AbstractC18817l abstractC18817lM25061c4;
        AbstractC18817l abstractC18817lM25061c5;
        AbstractC18817l abstractC18817lM25061c6;
        C18831z c18831z = new C18831z();
        Integer num = artwork.width;
        if (num == null || (abstractC18817lM25060b = C18818m.m25060b(Integer.valueOf(num.intValue()))) == null) {
            abstractC18817lM25060b = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25060b, "width");
        Integer num2 = artwork.height;
        if (num2 == null || (abstractC18817lM25060b2 = C18818m.m25060b(Integer.valueOf(num2.intValue()))) == null) {
            abstractC18817lM25060b2 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25060b2, "height");
        String str = artwork.url;
        if (str == null || (abstractC18817lM25061c = C18818m.m25061c(str)) == null) {
            abstractC18817lM25061c = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c, "url");
        String str2 = artwork.bgColor;
        if (str2 == null || (abstractC18817lM25061c2 = C18818m.m25061c(str2)) == null) {
            abstractC18817lM25061c2 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c2, ArtworkUrlBgColorTypeAdapter.FIELD_NAME_BACKGROUND_COLOR);
        String str3 = artwork.textColor1;
        if (str3 == null || (abstractC18817lM25061c3 = C18818m.m25061c(str3)) == null) {
            abstractC18817lM25061c3 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c3, "textColor1");
        String str4 = artwork.textColor2;
        if (str4 == null || (abstractC18817lM25061c4 = C18818m.m25061c(str4)) == null) {
            abstractC18817lM25061c4 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c4, "textColor2");
        String str5 = artwork.textColor3;
        if (str5 == null || (abstractC18817lM25061c5 = C18818m.m25061c(str5)) == null) {
            abstractC18817lM25061c5 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c5, "textColor3");
        String str6 = artwork.textColor4;
        if (str6 == null || (abstractC18817lM25061c6 = C18818m.m25061c(str6)) == null) {
            abstractC18817lM25061c6 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c6, "textColor4");
        C18810e c18810e = new C18810e();
        _init_$lambda$29$lambda$28$lambda$24(artwork, c18810e);
        c18831z.m25080b(c18810e.m25056b(), "imageTraits");
        C18810e c18810e2 = new C18810e();
        _init_$lambda$29$lambda$28$lambda$26(artwork, c18810e2);
        c18831z.m25080b(c18810e2.m25056b(), "textGradient");
        Gradient gradient = artwork.gradient;
        if (gradient != null) {
            c18831z.m25080b(gradient.toJsonElement(), Display.DECORATION_GRADIENT);
        }
        return c18831z.m25079a().toString();
    }

    private static final Unit _init_$lambda$29$lambda$28$lambda$24(Artwork artwork, C18810e putJsonArray) {
        C19981l.m26525g(putJsonArray, "$this$putJsonArray");
        String[] strArr = artwork.imageTraits;
        if (strArr != null) {
            for (String str : strArr) {
                putJsonArray.m25055a(C18818m.m25061c(str));
            }
        }
        return Unit.f64582a;
    }

    private static final Unit _init_$lambda$29$lambda$28$lambda$26(Artwork artwork, C18810e putJsonArray) {
        C19981l.m26525g(putJsonArray, "$this$putJsonArray");
        String[] strArr = artwork.textGradient;
        if (strArr != null) {
            for (String str : strArr) {
                putJsonArray.m25055a(C18818m.m25061c(str));
            }
        }
        return Unit.f64582a;
    }

    private final String getLazyJsonString() {
        return (String) this.lazyJsonString.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lazyJsonString_delegate$lambda$14(Artwork artwork) {
        AbstractC18817l abstractC18817lM25060b;
        AbstractC18817l abstractC18817lM25060b2;
        AbstractC18817l abstractC18817lM25061c;
        AbstractC18817l abstractC18817lM25061c2;
        AbstractC18817l abstractC18817lM25061c3;
        AbstractC18817l abstractC18817lM25061c4;
        AbstractC18817l abstractC18817lM25061c5;
        AbstractC18817l abstractC18817lM25061c6;
        C18831z c18831z = new C18831z();
        Integer num = artwork.width;
        if (num == null || (abstractC18817lM25060b = C18818m.m25060b(Integer.valueOf(num.intValue()))) == null) {
            abstractC18817lM25060b = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25060b, "width");
        Integer num2 = artwork.height;
        if (num2 == null || (abstractC18817lM25060b2 = C18818m.m25060b(Integer.valueOf(num2.intValue()))) == null) {
            abstractC18817lM25060b2 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25060b2, "height");
        String str = artwork.url;
        if (str == null || (abstractC18817lM25061c = C18818m.m25061c(str)) == null) {
            abstractC18817lM25061c = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c, "url");
        String str2 = artwork.bgColor;
        if (str2 == null || (abstractC18817lM25061c2 = C18818m.m25061c(str2)) == null) {
            abstractC18817lM25061c2 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c2, ArtworkUrlBgColorTypeAdapter.FIELD_NAME_BACKGROUND_COLOR);
        String str3 = artwork.textColor1;
        if (str3 == null || (abstractC18817lM25061c3 = C18818m.m25061c(str3)) == null) {
            abstractC18817lM25061c3 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c3, "textColor1");
        String str4 = artwork.textColor2;
        if (str4 == null || (abstractC18817lM25061c4 = C18818m.m25061c(str4)) == null) {
            abstractC18817lM25061c4 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c4, "textColor2");
        String str5 = artwork.textColor3;
        if (str5 == null || (abstractC18817lM25061c5 = C18818m.m25061c(str5)) == null) {
            abstractC18817lM25061c5 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c5, "textColor3");
        String str6 = artwork.textColor4;
        if (str6 == null || (abstractC18817lM25061c6 = C18818m.m25061c(str6)) == null) {
            abstractC18817lM25061c6 = C18828w.INSTANCE;
        }
        c18831z.m25080b(abstractC18817lM25061c6, "textColor4");
        C18810e c18810e = new C18810e();
        lazyJsonString_delegate$lambda$14$lambda$13$lambda$9(artwork, c18810e);
        c18831z.m25080b(c18810e.m25056b(), "imageTraits");
        C18810e c18810e2 = new C18810e();
        lazyJsonString_delegate$lambda$14$lambda$13$lambda$11(artwork, c18810e2);
        c18831z.m25080b(c18810e2.m25056b(), "textGradient");
        Gradient gradient = artwork.gradient;
        if (gradient != null) {
            c18831z.m25080b(gradient.toJsonElement(), Display.DECORATION_GRADIENT);
        }
        return c18831z.m25079a().toString();
    }

    private static final Unit lazyJsonString_delegate$lambda$14$lambda$13$lambda$11(Artwork artwork, C18810e putJsonArray) {
        C19981l.m26525g(putJsonArray, "$this$putJsonArray");
        String[] strArr = artwork.textGradient;
        if (strArr != null) {
            for (String str : strArr) {
                putJsonArray.m25055a(C18818m.m25061c(str));
            }
        }
        return Unit.f64582a;
    }

    private static final Unit lazyJsonString_delegate$lambda$14$lambda$13$lambda$9(Artwork artwork, C18810e putJsonArray) {
        C19981l.m26525g(putJsonArray, "$this$putJsonArray");
        String[] strArr = artwork.imageTraits;
        if (strArr != null) {
            for (String str : strArr) {
                putJsonArray.m25055a(C18818m.m25061c(str));
            }
        }
        return Unit.f64582a;
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Artwork self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.width != null) {
            output.mo3434Z(serialDesc, 0, C18521J.f59822a, self.width);
        }
        if (output.mo24452u0(serialDesc) || self.height != null) {
            output.mo3434Z(serialDesc, 1, C18521J.f59822a, self.height);
        }
        if (output.mo24452u0(serialDesc) || self.url != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.url);
        }
        if (output.mo24452u0(serialDesc) || self.bgColor != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.bgColor);
        }
        if (output.mo24452u0(serialDesc) || self.textColor1 != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.textColor1);
        }
        if (output.mo24452u0(serialDesc) || self.textColor2 != null) {
            output.mo3434Z(serialDesc, 5, C18566o0.f59891a, self.textColor2);
        }
        if (output.mo24452u0(serialDesc) || self.textColor3 != null) {
            output.mo3434Z(serialDesc, 6, C18566o0.f59891a, self.textColor3);
        }
        if (output.mo24452u0(serialDesc) || self.textColor4 != null) {
            output.mo3434Z(serialDesc, 7, C18566o0.f59891a, self.textColor4);
        }
        if (output.mo24452u0(serialDesc) || self.imageTraits != null) {
            output.mo3434Z(serialDesc, 8, interfaceC10091cArr[8], self.imageTraits);
        }
        if (output.mo24452u0(serialDesc) || self.textGradient != null) {
            output.mo3434Z(serialDesc, 9, interfaceC10091cArr[9], self.textGradient);
        }
        if (output.mo24452u0(serialDesc) || self.gradient != null) {
            output.mo3434Z(serialDesc, 10, Gradient$$serializer.INSTANCE, self.gradient);
        }
        if (output.mo24452u0(serialDesc) || self.darkFlavor != null) {
            output.mo3434Z(serialDesc, 11, Artwork$$serializer.INSTANCE, self.darkFlavor);
        }
        if (output.mo24452u0(serialDesc) || self.lightFlavor != null) {
            output.mo3434Z(serialDesc, 12, Artwork$$serializer.INSTANCE, self.lightFlavor);
        }
        if (output.mo24452u0(serialDesc) || self.hasP3 != null) {
            output.mo3434Z(serialDesc, 13, C18551h.f59868a, self.hasP3);
        }
        if (!output.mo24452u0(serialDesc) && self.recommendedCropCodes == null) {
            return;
        }
        output.mo3434Z(serialDesc, 14, interfaceC10091cArr[14], self.recommendedCropCodes);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String[] getTextGradient() {
        return this.textGradient;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Gradient getGradient() {
        return this.gradient;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Artwork getDarkFlavor() {
        return this.darkFlavor;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Artwork getLightFlavor() {
        return this.lightFlavor;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getHasP3() {
        return this.hasP3;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String[] getRecommendedCropCodes() {
        return this.recommendedCropCodes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTextColor1() {
        return this.textColor1;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTextColor2() {
        return this.textColor2;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTextColor3() {
        return this.textColor3;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTextColor4() {
        return this.textColor4;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String[] getImageTraits() {
        return this.imageTraits;
    }

    public final Artwork copy(Integer width, Integer height, String url, String bgColor, String textColor1, String textColor2, String textColor3, String textColor4, String[] imageTraits, String[] textGradient, Gradient gradient, Artwork darkFlavor, Artwork lightFlavor, Boolean hasP3, String[] recommendedCropCodes) {
        return new Artwork(width, height, url, bgColor, textColor1, textColor2, textColor3, textColor4, imageTraits, textGradient, gradient, darkFlavor, lightFlavor, hasP3, recommendedCropCodes);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Artwork)) {
            return false;
        }
        Artwork artwork = (Artwork) other;
        return C19981l.m26521c(this.width, artwork.width) && C19981l.m26521c(this.height, artwork.height) && C19981l.m26521c(this.url, artwork.url) && C19981l.m26521c(this.bgColor, artwork.bgColor) && C19981l.m26521c(this.textColor1, artwork.textColor1) && C19981l.m26521c(this.textColor2, artwork.textColor2) && C19981l.m26521c(this.textColor3, artwork.textColor3) && C19981l.m26521c(this.textColor4, artwork.textColor4) && C19981l.m26521c(this.imageTraits, artwork.imageTraits) && C19981l.m26521c(this.textGradient, artwork.textGradient) && C19981l.m26521c(this.gradient, artwork.gradient) && C19981l.m26521c(this.darkFlavor, artwork.darkFlavor) && C19981l.m26521c(this.lightFlavor, artwork.lightFlavor) && C19981l.m26521c(this.hasP3, artwork.hasP3) && C19981l.m26521c(this.recommendedCropCodes, artwork.recommendedCropCodes);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final Artwork getDarkFlavor() {
        return this.darkFlavor;
    }

    public final Gradient getGradient() {
        return this.gradient;
    }

    public final Boolean getHasP3() {
        return this.hasP3;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String[] getImageTraits() {
        return this.imageTraits;
    }

    public final Artwork getLightFlavor() {
        return this.lightFlavor;
    }

    public final String[] getRecommendedCropCodes() {
        return this.recommendedCropCodes;
    }

    public final String getTextColor1() {
        return this.textColor1;
    }

    public final String getTextColor2() {
        return this.textColor2;
    }

    public final String getTextColor3() {
        return this.textColor3;
    }

    public final String getTextColor4() {
        return this.textColor4;
    }

    public final String[] getTextGradient() {
        return this.textGradient;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        Integer num = this.width;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.height;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.url;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bgColor;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColor1;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColor2;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.textColor3;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.textColor4;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String[] strArr = this.imageTraits;
        int iHashCode9 = (iHashCode8 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.textGradient;
        int iHashCode10 = (iHashCode9 + (strArr2 == null ? 0 : Arrays.hashCode(strArr2))) * 31;
        Gradient gradient = this.gradient;
        int iHashCode11 = (iHashCode10 + (gradient == null ? 0 : gradient.hashCode())) * 31;
        Artwork artwork = this.darkFlavor;
        int iHashCode12 = (iHashCode11 + (artwork == null ? 0 : artwork.hashCode())) * 31;
        Artwork artwork2 = this.lightFlavor;
        int iHashCode13 = (iHashCode12 + (artwork2 == null ? 0 : artwork2.hashCode())) * 31;
        Boolean bool = this.hasP3;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        String[] strArr3 = this.recommendedCropCodes;
        return iHashCode14 + (strArr3 != null ? Arrays.hashCode(strArr3) : 0);
    }

    public final String toJSON() {
        return getLazyJsonString();
    }

    public String toString() {
        Integer num = this.width;
        Integer num2 = this.height;
        String str = this.url;
        String str2 = this.bgColor;
        String str3 = this.textColor1;
        String str4 = this.textColor2;
        String str5 = this.textColor3;
        String str6 = this.textColor4;
        String string = Arrays.toString(this.imageTraits);
        String string2 = Arrays.toString(this.textGradient);
        Gradient gradient = this.gradient;
        Artwork artwork = this.darkFlavor;
        Artwork artwork2 = this.lightFlavor;
        Boolean bool = this.hasP3;
        String string3 = Arrays.toString(this.recommendedCropCodes);
        StringBuilder sb2 = new StringBuilder("Artwork(width=");
        sb2.append(num);
        sb2.append(", height=");
        sb2.append(num2);
        sb2.append(", url=");
        C1505A.m2596c(sb2, str, ", bgColor=", str2, ", textColor1=");
        C1505A.m2596c(sb2, str3, ", textColor2=", str4, ", textColor3=");
        C1505A.m2596c(sb2, str5, ", textColor4=", str6, ", imageTraits=");
        C1505A.m2596c(sb2, string, ", textGradient=", string2, ", gradient=");
        sb2.append(gradient);
        sb2.append(", darkFlavor=");
        sb2.append(artwork);
        sb2.append(", lightFlavor=");
        sb2.append(artwork2);
        sb2.append(", hasP3=");
        sb2.append(bool);
        sb2.append(", recommendedCropCodes=");
        return C2446B.m3847a(sb2, string3, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        C19981l.m26525g(dest, "dest");
        Integer num = this.width;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.height;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.url);
        dest.writeString(this.bgColor);
        dest.writeString(this.textColor1);
        dest.writeString(this.textColor2);
        dest.writeString(this.textColor3);
        dest.writeString(this.textColor4);
        dest.writeStringArray(this.imageTraits);
        dest.writeStringArray(this.textGradient);
        Gradient gradient = this.gradient;
        if (gradient == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gradient.writeToParcel(dest, flags);
        }
        Artwork artwork = this.darkFlavor;
        if (artwork == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            artwork.writeToParcel(dest, flags);
        }
        Artwork artwork2 = this.lightFlavor;
        if (artwork2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            artwork2.writeToParcel(dest, flags);
        }
        Boolean bool = this.hasP3;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeStringArray(this.recommendedCropCodes);
    }

    public /* synthetic */ Artwork(int i10, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String[] strArr2, Gradient gradient, Artwork artwork, Artwork artwork2, Boolean bool, String[] strArr3, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.width = null;
        } else {
            this.width = num;
        }
        if ((i10 & 2) == 0) {
            this.height = null;
        } else {
            this.height = num2;
        }
        if ((i10 & 4) == 0) {
            this.url = null;
        } else {
            this.url = str;
        }
        if ((i10 & 8) == 0) {
            this.bgColor = null;
        } else {
            this.bgColor = str2;
        }
        if ((i10 & 16) == 0) {
            this.textColor1 = null;
        } else {
            this.textColor1 = str3;
        }
        if ((i10 & 32) == 0) {
            this.textColor2 = null;
        } else {
            this.textColor2 = str4;
        }
        if ((i10 & 64) == 0) {
            this.textColor3 = null;
        } else {
            this.textColor3 = str5;
        }
        if ((i10 & 128) == 0) {
            this.textColor4 = null;
        } else {
            this.textColor4 = str6;
        }
        if ((i10 & 256) == 0) {
            this.imageTraits = null;
        } else {
            this.imageTraits = strArr;
        }
        if ((i10 & 512) == 0) {
            this.textGradient = null;
        } else {
            this.textGradient = strArr2;
        }
        if ((i10 & 1024) == 0) {
            this.gradient = null;
        } else {
            this.gradient = gradient;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.darkFlavor = null;
        } else {
            this.darkFlavor = artwork;
        }
        if ((i10 & 4096) == 0) {
            this.lightFlavor = null;
        } else {
            this.lightFlavor = artwork2;
        }
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.hasP3 = null;
        } else {
            this.hasP3 = bool;
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
            this.recommendedCropCodes = null;
        } else {
            this.recommendedCropCodes = strArr3;
        }
        this.lazyJsonString = C8535l.m11031b(new C4227l(this, 8));
    }

    public Artwork(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String[] strArr2, Gradient gradient, Artwork artwork, Artwork artwork2, Boolean bool, String[] strArr3) {
        this.width = num;
        this.height = num2;
        this.url = str;
        this.bgColor = str2;
        this.textColor1 = str3;
        this.textColor2 = str4;
        this.textColor3 = str5;
        this.textColor4 = str6;
        this.imageTraits = strArr;
        this.textGradient = strArr2;
        this.gradient = gradient;
        this.darkFlavor = artwork;
        this.lightFlavor = artwork2;
        this.hasP3 = bool;
        this.recommendedCropCodes = strArr3;
        this.lazyJsonString = C8535l.m11031b(new C5815t(this, 8));
    }

    public static /* synthetic */ void getBgColor$annotations() {
    }

    public static /* synthetic */ void getHasP3$annotations() {
    }

    public static /* synthetic */ void getHeight$annotations() {
    }

    public static /* synthetic */ void getRecommendedCropCodes$annotations() {
    }

    public static /* synthetic */ void getTextColor1$annotations() {
    }

    public static /* synthetic */ void getTextColor2$annotations() {
    }

    public static /* synthetic */ void getTextColor3$annotations() {
    }

    public static /* synthetic */ void getTextColor4$annotations() {
    }

    public static /* synthetic */ void getUrl$annotations() {
    }

    public static /* synthetic */ void getWidth$annotations() {
    }

    public /* synthetic */ Artwork(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String[] strArr2, Gradient gradient, Artwork artwork, Artwork artwork2, Boolean bool, String[] strArr3, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : strArr, (i10 & 512) != 0 ? null : strArr2, (i10 & 1024) != 0 ? null : gradient, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : artwork, (i10 & 4096) != 0 ? null : artwork2, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : bool, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? null : strArr3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Artwork(String artworkUrl) {
        this((Integer) null, (Integer) null, artworkUrl, (String) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (String[]) null, (Gradient) null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 30720, (C19976g) null);
        C19981l.m26525g(artworkUrl, "artworkUrl");
    }
}
