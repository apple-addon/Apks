package E7;

import J3.B;
import Nj.C1699g;
import Nj.Y;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.N;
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
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3204c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<String, String> f3205a = new E7.b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W2 f3206b = new W2();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3208b;

        public a(String str, String str2) {
            this.f3207a = str;
            this.f3208b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f3207a, aVar.f3207a) && kotlin.jvm.internal.l.c(this.f3208b, aVar.f3208b);
        }

        public final int hashCode() {
            String str = this.f3207a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f3208b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ArtworkBgColors(motion=");
            sb2.append(this.f3207a);
            sb2.append(", static=");
            return B.a(sb2, this.f3208b, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(bVarArr);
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

    /* JADX INFO: renamed from: E7.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0035c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f3210b;

        public C0035c(String str, b source) {
            kotlin.jvm.internal.l.g(source, "source");
            this.f3209a = str;
            this.f3210b = source;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0035c)) {
                return false;
            }
            C0035c c0035c = (C0035c) obj;
            return kotlin.jvm.internal.l.c(this.f3209a, c0035c.f3209a) && this.f3210b == c0035c.f3210b;
        }

        public final int hashCode() {
            String str = this.f3209a;
            return this.f3210b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public final String toString() {
            return "ResolvedAsset(url=" + this.f3209a + ", source=" + this.f3210b + ")";
        }
    }

    public c(Object obj) {
    }

    public static boolean a(MediaEntity mediaEntity) {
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

    public static a c(MediaEntity mediaEntity, boolean z10, EditorialVideo editorialVideo) {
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

    public static boolean e(MediaEntity mediaEntity) {
        if ((mediaEntity instanceof LibraryAlbum) || (mediaEntity instanceof LibraryPlaylist)) {
            return true;
        }
        return (mediaEntity instanceof Playlist) && mediaEntity.isUserCreatedPlaylist();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(MediaEntity mediaEntity, ArtworkVariantType artworkVariantType, p150gi.c cVar) throws Throwable {
        d dVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f3214d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f3214d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objF = dVar.f3212b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f3214d;
        if (i11 == 0) {
            p020ai.r.b(objF);
            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
            if (collectionItemView == null) {
                return Unit.f62964a;
            }
            MutableLiveData mutableLiveData = new MutableLiveData();
            N.INSTANCE.x(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, true), artworkVariantType);
            Xj.c cVar2 = Y.f13596a;
            Oj.e eVarZ0 = Uj.q.f22955a.z0();
            e eVar = new e(mutableLiveData, null);
            dVar.f3211a = artworkVariantType;
            dVar.f3214d = 1;
            objF = C1699g.f(eVarZ0, eVar, dVar);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            artworkVariantType = dVar.f3211a;
            p020ai.r.b(objF);
        }
        if (((String[]) objF) == null) {
            Objects.toString(artworkVariantType);
        }
        return Unit.f62964a;
    }

    public final C0035c d(MediaEntity mediaEntity, boolean z10, EditorialVideo editorialVideo, boolean z11) {
        Map<ArtworkVariantType, String> allArtworkTokens;
        if (e(mediaEntity)) {
            ArtworkVariantType artworkVariantType = z10 ? ArtworkVariantType.PORTRAIT_MOTION : ArtworkVariantType.MOTION;
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            String str = (libraryAttributes == null || (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) == null) ? null : allArtworkTokens.get(artworkVariantType);
            Long persistentId = mediaEntity.getPersistentId();
            if (str != null && str.length() != 0 && persistentId != null) {
                return new C0035c(this.f3205a.invoke(N.q(persistentId.longValue(), str, artworkVariantType)), b.LIBRARY);
            }
        }
        if (z11) {
            return new C0035c(editorialVideo != null ? editorialVideo.getVideo() : null, b.CATALOG);
        }
        return new C0035c(null, b.CATALOG);
    }
}
