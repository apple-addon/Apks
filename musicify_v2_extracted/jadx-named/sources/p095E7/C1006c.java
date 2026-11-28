package p095E7;

import ai.C8541r;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.ArtworkVariant;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.ArtworkVariants;
import com.apple.android.music.model.ArtworkVariantsInfo;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ColorInfo;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.JoeColor;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;
import p829q8.C22245W2;

/* JADX INFO: renamed from: E7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1006c {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f3209c = 0;

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<String, String> f3210a = new C1005b(0);

    /* JADX INFO: renamed from: b */
    public final C22245W2 f3211b = new C22245W2();

    /* JADX INFO: renamed from: E7.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f3212a;

        /* JADX INFO: renamed from: b */
        public final String f3213b;

        public a(String str, String str2) {
            this.f3212a = str;
            this.f3213b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f3212a, aVar.f3212a) && C19981l.m26521c(this.f3213b, aVar.f3213b);
        }

        public final int hashCode() {
            String str = this.f3212a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f3213b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ArtworkBgColors(motion=");
            sb2.append(this.f3212a);
            sb2.append(", static=");
            return C2446B.m3847a(sb2, this.f3213b, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: E7.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b CATALOG;
        public static final b LIBRARY;

        static {
            b bVar = new b("LIBRARY", 0);
            LIBRARY = bVar;
            b bVar2 = new b("CATALOG", 1);
            CATALOG = bVar2;
            b[] bVarArr = {bVar, bVar2};
            $VALUES = bVarArr;
            $ENTRIES = C17167h0.m21477e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: E7.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f3214a;

        /* JADX INFO: renamed from: b */
        public final b f3215b;

        public c(String str, b source) {
            C19981l.m26525g(source, "source");
            this.f3214a = str;
            this.f3215b = source;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f3214a, cVar.f3214a) && this.f3215b == cVar.f3215b;
        }

        public final int hashCode() {
            String str = this.f3214a;
            return this.f3215b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public final String toString() {
            return "ResolvedAsset(url=" + this.f3214a + ", source=" + this.f3215b + ")";
        }
    }

    public C1006c(Object obj) {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1728a(MediaEntity mediaEntity) {
        Map<ArtworkVariantType, String> allArtworkTokens;
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        if (libraryAttributes != null && (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) != null) {
            String str = allArtworkTokens.get(ArtworkVariantType.PORTRAIT_MOTION);
            boolean z10 = str == null || str.length() == 0;
            String str2 = allArtworkTokens.get(ArtworkVariantType.PORTRAIT);
            boolean z11 = str2 == null || str2.length() == 0;
            if (!z10 || !z11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static a m1729c(MediaEntity mediaEntity, boolean z10, EditorialVideo editorialVideo) {
        String editorialArtworkBGColor;
        ArtworkVariant motion3x4;
        JoeColor joeColor;
        ArtworkVariant motionSquare;
        ArtworkVariant static3x4;
        JoeColor joeColor2;
        ArtworkVariant staticSquare;
        CoverArtworkRecipe coverArtworkRecipe;
        ColorInfo colorInfo;
        ArtworkVariantsInfo artworkVariantsInfo;
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
        ArtworkVariants artworkContentMap = (collectionItemView == null || (artworkVariantsInfo = collectionItemView.getArtworkVariantsInfo()) == null) ? null : artworkVariantsInfo.getArtworkContentMap();
        String color4 = (collectionItemView == null || (coverArtworkRecipe = collectionItemView.getCoverArtworkRecipe()) == null || (colorInfo = coverArtworkRecipe.getColorInfo()) == null) ? null : colorInfo.getColor4();
        String bgColor = (artworkContentMap == null || (!z10 ? !((static3x4 = artworkContentMap.getStatic3x4()) == null || (joeColor2 = static3x4.getJoeColor()) == null) : !((staticSquare = artworkContentMap.getStaticSquare()) == null || (joeColor2 = staticSquare.getJoeColor()) == null))) ? null : joeColor2.getBgColor();
        String bgColor2 = (artworkContentMap == null || (!z10 ? !((motion3x4 = artworkContentMap.getMotion3x4()) == null || (joeColor = motion3x4.getJoeColor()) == null) : !((motionSquare = artworkContentMap.getMotionSquare()) == null || (joeColor = motionSquare.getJoeColor()) == null))) ? null : joeColor.getBgColor();
        String artworkBGColor = artworkContentMap != null ? collectionItemView.getArtworkBGColor() : null;
        if (bgColor != null) {
            editorialArtworkBGColor = bgColor;
        } else if (artworkBGColor != null) {
            editorialArtworkBGColor = artworkBGColor;
        } else if (color4 == null) {
            editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor((z10 ? EditorialVideo.Flavor.DETAIL_SQUARE : EditorialVideo.Flavor.DETAIL_TALL).getFallbackArt(), true);
            if (editorialArtworkBGColor == null) {
                editorialArtworkBGColor = mediaEntity.getArtworkBGColor();
            }
        } else {
            editorialArtworkBGColor = color4;
        }
        if (bgColor2 != null) {
            color4 = bgColor2;
        } else if (bgColor != null) {
            color4 = bgColor;
        } else if (artworkBGColor != null) {
            color4 = artworkBGColor;
        } else if (color4 == null) {
            String previewFrameArtworkBGColor = editorialVideo != null ? editorialVideo.getPreviewFrameArtworkBGColor() : null;
            if (previewFrameArtworkBGColor == null) {
                color4 = mediaEntity.getEditorialArtworkBGColor((z10 ? EditorialVideo.Flavor.DETAIL_SQUARE : EditorialVideo.Flavor.DETAIL_TALL).getFallbackArt(), true);
                if (color4 == null) {
                    color4 = mediaEntity.getArtworkBGColor();
                }
            } else {
                color4 = previewFrameArtworkBGColor;
            }
        }
        return new a(color4, editorialArtworkBGColor);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m1730e(MediaEntity mediaEntity) {
        if ((mediaEntity instanceof LibraryAlbum) || (mediaEntity instanceof LibraryPlaylist)) {
            return true;
        }
        return (mediaEntity instanceof Playlist) && mediaEntity.isUserCreatedPlaylist();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m1731b(MediaEntity mediaEntity, ArtworkVariantType artworkVariantType, AbstractC18775c abstractC18775c) throws Throwable {
        C1007d c1007d;
        if (abstractC18775c instanceof C1007d) {
            c1007d = (C1007d) abstractC18775c;
            int i10 = c1007d.f3219d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1007d.f3219d = i10 - Integer.MIN_VALUE;
            } else {
                c1007d = new C1007d(this, abstractC18775c);
            }
        } else {
            c1007d = new C1007d(this, abstractC18775c);
        }
        Object objM6224f = c1007d.f3217b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1007d.f3219d;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
            if (collectionItemView == null) {
                return Unit.f64582a;
            }
            MutableLiveData mutableLiveData = new MutableLiveData();
            EnumC11551N.INSTANCE.m15831x(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, true), artworkVariantType);
            C7858c c7858c = C4087Y.f13770a;
            AbstractC4538e abstractC4538eMo6852z0 = C6890q.f23247a.mo6852z0();
            C1008e c1008e = new C1008e(mutableLiveData, null);
            c1007d.f3216a = artworkVariantType;
            c1007d.f3219d = 1;
            objM6224f = C4101g.m6224f(abstractC4538eMo6852z0, c1008e, c1007d);
            if (objM6224f == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            artworkVariantType = c1007d.f3216a;
            C8541r.m11034b(objM6224f);
        }
        if (((String[]) objM6224f) == null) {
            Objects.toString(artworkVariantType);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: d */
    public final c m1732d(MediaEntity mediaEntity, boolean z10, EditorialVideo editorialVideo, boolean z11) {
        Map<ArtworkVariantType, String> allArtworkTokens;
        if (m1730e(mediaEntity)) {
            ArtworkVariantType artworkVariantType = z10 ? ArtworkVariantType.PORTRAIT_MOTION : ArtworkVariantType.MOTION;
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            String str = (libraryAttributes == null || (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) == null) ? null : allArtworkTokens.get(artworkVariantType);
            Long persistentId = mediaEntity.getPersistentId();
            if (str != null && str.length() != 0 && persistentId != null) {
                return new c(this.f3210a.invoke(EnumC11551N.m15823q(persistentId.longValue(), str, artworkVariantType)), b.LIBRARY);
            }
        }
        if (z11) {
            return new c(editorialVideo != null ? editorialVideo.getVideo() : null, b.CATALOG);
        }
        return new c(null, b.CATALOG);
    }
}
