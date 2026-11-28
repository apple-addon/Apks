package com.apple.android.music.common;

import C3.C0993k;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.C4158k0;
import com.apple.android.music.utils.C4173s0;
import com.apple.android.music.utils.f1;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p338q8.InterfaceC6171w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f40455a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40456a;

        static {
            int[] iArr = new int[q8.G0.c.values().length];
            f40456a = iArr;
            try {
                iArr[q8.G0.c.SOCIAL_PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f40456a[q8.G0.c.MULTIPLY_SHOWCASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static p015ad.h a(InterfaceC3450b interfaceC3450b, int i10, q8.G0.c cVar, CollectionItemView collectionItemView, String str) {
        boolean z10;
        p015ad.h hVar = new p015ad.h();
        hVar.B(interfaceC3450b.getContext().getTheme());
        if (i10 != 0) {
            hVar = hVar.j(interfaceC3450b.getContext().getTheme().getDrawable(i10));
        }
        if (cVar != null) {
            int i11 = a.f40456a[cVar.ordinal()];
            if (i11 == 1) {
                hVar = hVar.D(new C4158k0(f1.f()));
            } else if (i11 == 2) {
                hVar = hVar.D(new C4173s0(f1.f()));
            }
        }
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        if (!mediaPlaybackPreferences.getUseCellularData(AppleMusicApplication.a.a())) {
            p144gc.d dVarD = p144gc.d.d();
            Context contextA = AppleMusicApplication.a.a();
            dVarD.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            AtomicReference<gc.d.c> atomicReference = dVarD.f58715f;
            gc.d.c cVar2 = atomicReference.get();
            if (cVar2 == null || jElapsedRealtime - cVar2.f58718b >= 1000) {
                boolean zE = p144gc.d.e(contextA);
                atomicReference.set(new gc.d.c(jElapsedRealtime, zE));
                z10 = zE;
            } else {
                z10 = cVar2.f58717a;
            }
            if (z10) {
                File file = p179i7.a.f59678a;
                if (str != null && str.contains("https:")) {
                    hVar = (p015ad.h) hVar.o();
                }
            }
        }
        if (collectionItemView instanceof PlaylistCollectionItem) {
            PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
            if (playlistCollectionItem.isOwner() && playlistCollectionItem.isHasCloudArtwork()) {
                return hVar.z(new p081dd.d(p179i7.j.INSTANCE.r(collectionItemView.getPersistentId())));
            }
        }
        return hVar;
    }

    public static p199j7.a b(int i10) {
        if (i10 != 2) {
            if (i10 == 4 || i10 == 6 || i10 == 9) {
                return p199j7.a.SQUARE_CENTER_CROP;
            }
            if (i10 != 14 && i10 != 27) {
                if (i10 != 30) {
                    return null;
                }
                return p199j7.a.SPECIFIC_RECTANGLE;
            }
        }
        return p199j7.a.BOUNDED_BOX;
    }

    public static Mh.l c(M6.d dVar, String str) {
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
            C0993k.e();
            return null;
        }
        AtomicReference atomicReference = new AtomicReference(null);
        return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).q(Collections.singletonList(dVar)).h(new F(dVar, atomicReference, str));
    }

    public static boolean d(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof PlaylistCollectionItem) {
            return "error url".equals(collectionItemView.getImageUrl());
        }
        if (collectionItemView == null || !"error url".equals(collectionItemView.getImageUrl())) {
            return collectionItemView != null && collectionItemView.getContentType() == 43;
        }
        return true;
    }

    public static void e(InterfaceC3450b interfaceC3450b, String[] strArr, CollectionItemView collectionItemView, int i10, q8.G0.c cVar) {
        interfaceC3450b.setPlaceholderId(i10);
        p015ad.h hVarA = cVar != null ? a(interfaceC3450b, i10, cVar, collectionItemView, null) : new p015ad.h().i(i10);
        if (collectionItemView != null && collectionItemView.isFolder()) {
            interfaceC3450b.e();
            return;
        }
        if (strArr != null && strArr.length > 0) {
            interfaceC3450b.g(hVarA, strArr);
            return;
        }
        if (collectionItemView == null || collectionItemView.getPersistentId() == 0) {
            interfaceC3450b.e();
            return;
        }
        if (collectionItemView.getImageUrls() != null && collectionItemView.getImageUrls().length > 0) {
            interfaceC3450b.g(hVarA, collectionItemView.getImageUrls());
            return;
        }
        if (collectionItemView.getImageUrl() != null && !collectionItemView.getImageUrl().isEmpty()) {
            interfaceC3450b.h(hVarA, null, collectionItemView.getImageUrl());
            return;
        }
        N n10 = N.INSTANCE;
        n10.getClass();
        n10.y(collectionItemView, ArtworkVariantType.DEFAULT);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void f(InterfaceC6171w0 interfaceC6171w0, InterfaceC3450b interfaceC3450b, String str, CollectionItemView collectionItemView, int i10, p199j7.a aVar, q8.G0.c cVar, ArtworkVariantType artworkVariantType) {
        boolean z10;
        p199j7.a aVarK;
        Context context = interfaceC3450b.getContext();
        ArtworkVariantType artworkVariantType2 = artworkVariantType == null ? ArtworkVariantType.DEFAULT : artworkVariantType;
        boolean z11 = d(collectionItemView) || (collectionItemView == null && "error url".equals(str));
        if (i10 != 0) {
            interfaceC3450b.setPlaceholderId(i10);
        }
        String imageUrlCacheKey = collectionItemView != null ? collectionItemView.getImageUrlCacheKey() : null;
        if (str == null || imageUrlCacheKey == null) {
            z10 = false;
        } else {
            try {
                if (p179i7.j.INSTANCE.q(imageUrlCacheKey) == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (IOException unused) {
            }
        }
        if (z11) {
            ((View) interfaceC3450b).setClipToOutline(true);
            interfaceC3450b.setScaleType(ImageView.ScaleType.FIT_XY);
            if (i10 != 0) {
                interfaceC3450b.setImageDrawable(context.getDrawable(i10));
                return;
            }
            return;
        }
        if (str != null && !str.isEmpty() && !z10) {
            if (aVar != null || collectionItemView == null) {
                aVarK = aVar;
            } else {
                aVarK = interfaceC6171w0 != null ? interfaceC6171w0.k(collectionItemView) : b(collectionItemView.getContentType());
            }
            if (collectionItemView != null && collectionItemView.getArtworkBGColor() != null) {
                String artworkBGColor = collectionItemView.getArtworkBGColor();
                if (com.apple.android.music.utils.F.o(artworkBGColor) == -1) {
                    artworkBGColor = com.apple.android.music.utils.F.j(context.getColor(R.color.artwork_background_color));
                }
                interfaceC3450b.setBackgroundColor(artworkBGColor);
            }
            p015ad.h hVarA = a(interfaceC3450b, i10, cVar, collectionItemView, str);
            if (collectionItemView == null || collectionItemView.getImageUrlCacheKey() == null) {
                interfaceC3450b.h(hVarA, aVarK, str);
                return;
            } else {
                interfaceC3450b.f(hVarA, aVarK, str, collectionItemView.getImageUrlCacheKey());
                return;
            }
        }
        if (collectionItemView != null && collectionItemView.getPersistentId() != 0) {
            if (z10) {
                collectionItemView.setImageUrl(null, artworkVariantType2);
            }
            N.INSTANCE.y(collectionItemView, artworkVariantType2);
            return;
        }
        if (collectionItemView != null && !collectionItemView.isInLibrary()) {
            interfaceC3450b.setScaleType(ImageView.ScaleType.FIT_XY);
            if (i10 != 0) {
                interfaceC3450b.setImageDrawable(context.getDrawable(i10));
                return;
            }
            return;
        }
        if (interfaceC3450b instanceof CustomImageView) {
            CustomImageView customImageView = (CustomImageView) interfaceC3450b;
            if (customImageView.getRoundedCornerRadius() > 0.0f) {
                if (customImageView.getBackgroundColor() == -1) {
                    customImageView.setBackgroundColor(com.apple.android.music.utils.F.j(context.getColor(R.color.artwork_background_color)));
                }
                if (i10 == 0) {
                    return;
                }
                com.bumptech.glide.c.d(context).r(Integer.valueOf(i10)).a(new p015ad.h().E(new Ic.g(new Rc.r(), new Rc.z((int) customImageView.getRoundedCornerRadius())), true)).O(customImageView);
                return;
            }
        }
        if (i10 != 0) {
            Drawable drawable = context.getDrawable(i10);
            interfaceC3450b.setScaleType(ImageView.ScaleType.FIT_XY);
            interfaceC3450b.setImageDrawable(drawable);
        }
    }
}
