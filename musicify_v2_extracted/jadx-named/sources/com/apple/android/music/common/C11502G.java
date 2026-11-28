package com.apple.android.music.common;

import ad.C8488h;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15570k0;
import com.apple.android.music.utils.C15586s0;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p047C3.C0532k;
import p183Ic.C2362g;
import p259M6.C3651d;
import p270Mh.C3758l;
import p369Rc.C5103r;
import p369Rc.C5111z;
import p604dd.C18096d;
import p658gc.C18715d;
import p689i7.C19116a;
import p689i7.EnumC19125j;
import p709j7.EnumC19326a;
import p829q8.C21972G0;
import p829q8.InterfaceC22696w0;

/* JADX INFO: renamed from: com.apple.android.music.common.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11502G {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f41640a = 0;

    /* JADX INFO: renamed from: com.apple.android.music.common.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41641a;

        static {
            int[] iArr = new int[C21972G0.c.values().length];
            f41641a = iArr;
            try {
                iArr[C21972G0.c.SOCIAL_PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41641a[C21972G0.c.MULTIPLY_SHOWCASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8488h m15775a(InterfaceC11819b interfaceC11819b, int i10, C21972G0.c cVar, CollectionItemView collectionItemView, String str) {
        boolean z10;
        C8488h c8488h = new C8488h();
        c8488h.mo9557B(interfaceC11819b.getContext().getTheme());
        if (i10 != 0) {
            c8488h = c8488h.mo9570j(interfaceC11819b.getContext().getTheme().getDrawable(i10));
        }
        if (cVar != null) {
            int i11 = a.f41641a[cVar.ordinal()];
            if (i11 == 1) {
                c8488h = c8488h.mo9559D(new C15570k0(C15557f1.m19402f()));
            } else if (i11 == 2) {
                c8488h = c8488h.mo9559D(new C15586s0(C15557f1.m19402f()));
            }
        }
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        if (!mediaPlaybackPreferences.getUseCellularData(AppleMusicApplication.C10541a.m15193a())) {
            C18715d c18715dM24829d = C18715d.m24829d();
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            c18715dM24829d.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            AtomicReference<C18715d.c> atomicReference = c18715dM24829d.f60272f;
            C18715d.c cVar2 = atomicReference.get();
            if (cVar2 == null || jElapsedRealtime - cVar2.f60275b >= 1000) {
                boolean zM24830e = C18715d.m24830e(contextM15193a);
                atomicReference.set(new C18715d.c(jElapsedRealtime, zM24830e));
                z10 = zM24830e;
            } else {
                z10 = cVar2.f60274a;
            }
            if (z10) {
                File file = C19116a.f61246a;
                if (str != null && str.contains("https:")) {
                    c8488h = (C8488h) c8488h.mo9572o();
                }
            }
        }
        if (collectionItemView instanceof PlaylistCollectionItem) {
            PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
            if (playlistCollectionItem.isOwner() && playlistCollectionItem.isHasCloudArtwork()) {
                return c8488h.mo9579z(new C18096d(EnumC19125j.INSTANCE.m25364r(collectionItemView.getPersistentId())));
            }
        }
        return c8488h;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC19326a m15776b(int i10) {
        if (i10 != 2) {
            if (i10 == 4 || i10 == 6 || i10 == 9) {
                return EnumC19326a.SQUARE_CENTER_CROP;
            }
            if (i10 != 14 && i10 != 27) {
                if (i10 != 30) {
                    return null;
                }
                return EnumC19326a.SPECIFIC_RECTANGLE;
            }
        }
        return EnumC19326a.BOUNDED_BOX;
    }

    /* JADX INFO: renamed from: c */
    public static C3758l m15777c(C3651d c3651d, String str) {
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            C0532k.m1028e();
            return null;
        }
        AtomicReference atomicReference = new AtomicReference(null);
        return ((C10503a) C10503a.m15114d0()).mo15093q(Collections.singletonList(c3651d)).m32293h(new C11500F(c3651d, atomicReference, str));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m15778d(CollectionItemView collectionItemView) {
        if (collectionItemView instanceof PlaylistCollectionItem) {
            return "error url".equals(collectionItemView.getImageUrl());
        }
        if (collectionItemView == null || !"error url".equals(collectionItemView.getImageUrl())) {
            return collectionItemView != null && collectionItemView.getContentType() == 43;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static void m15779e(InterfaceC11819b interfaceC11819b, String[] strArr, CollectionItemView collectionItemView, int i10, C21972G0.c cVar) {
        interfaceC11819b.setPlaceholderId(i10);
        C8488h c8488hM15775a = cVar != null ? m15775a(interfaceC11819b, i10, cVar, collectionItemView, null) : new C8488h().mo9569i(i10);
        if (collectionItemView != null && collectionItemView.isFolder()) {
            interfaceC11819b.mo15757e();
            return;
        }
        if (strArr != null && strArr.length > 0) {
            interfaceC11819b.mo15759g(c8488hM15775a, strArr);
            return;
        }
        if (collectionItemView == null || collectionItemView.getPersistentId() == 0) {
            interfaceC11819b.mo15757e();
            return;
        }
        if (collectionItemView.getImageUrls() != null && collectionItemView.getImageUrls().length > 0) {
            interfaceC11819b.mo15759g(c8488hM15775a, collectionItemView.getImageUrls());
            return;
        }
        if (collectionItemView.getImageUrl() != null && !collectionItemView.getImageUrl().isEmpty()) {
            interfaceC11819b.mo15760h(c8488hM15775a, null, collectionItemView.getImageUrl());
            return;
        }
        EnumC11551N enumC11551N = EnumC11551N.INSTANCE;
        enumC11551N.getClass();
        enumC11551N.m15832y(collectionItemView, ArtworkVariantType.DEFAULT);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static void m15780f(InterfaceC22696w0 interfaceC22696w0, InterfaceC11819b interfaceC11819b, String str, CollectionItemView collectionItemView, int i10, EnumC19326a enumC19326a, C21972G0.c cVar, ArtworkVariantType artworkVariantType) {
        boolean z10;
        EnumC19326a enumC19326aMo16510k;
        Context context = interfaceC11819b.getContext();
        ArtworkVariantType artworkVariantType2 = artworkVariantType == null ? ArtworkVariantType.DEFAULT : artworkVariantType;
        boolean z11 = m15778d(collectionItemView) || (collectionItemView == null && "error url".equals(str));
        if (i10 != 0) {
            interfaceC11819b.setPlaceholderId(i10);
        }
        String imageUrlCacheKey = collectionItemView != null ? collectionItemView.getImageUrlCacheKey() : null;
        if (str == null || imageUrlCacheKey == null) {
            z10 = false;
        } else {
            try {
                if (EnumC19125j.INSTANCE.m25363q(imageUrlCacheKey) == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (IOException unused) {
            }
        }
        if (z11) {
            ((View) interfaceC11819b).setClipToOutline(true);
            interfaceC11819b.setScaleType(ImageView.ScaleType.FIT_XY);
            if (i10 != 0) {
                interfaceC11819b.setImageDrawable(context.getDrawable(i10));
                return;
            }
            return;
        }
        if (str != null && !str.isEmpty() && !z10) {
            if (enumC19326a != null || collectionItemView == null) {
                enumC19326aMo16510k = enumC19326a;
            } else {
                enumC19326aMo16510k = interfaceC22696w0 != null ? interfaceC22696w0.mo16510k(collectionItemView) : m15776b(collectionItemView.getContentType());
            }
            if (collectionItemView != null && collectionItemView.getArtworkBGColor() != null) {
                String artworkBGColor = collectionItemView.getArtworkBGColor();
                if (C15493F.m19335o(artworkBGColor) == -1) {
                    artworkBGColor = C15493F.m19330j(context.getColor(R.color.artwork_background_color));
                }
                interfaceC11819b.setBackgroundColor(artworkBGColor);
            }
            C8488h c8488hM15775a = m15775a(interfaceC11819b, i10, cVar, collectionItemView, str);
            if (collectionItemView == null || collectionItemView.getImageUrlCacheKey() == null) {
                interfaceC11819b.mo15760h(c8488hM15775a, enumC19326aMo16510k, str);
                return;
            } else {
                interfaceC11819b.mo15758f(c8488hM15775a, enumC19326aMo16510k, str, collectionItemView.getImageUrlCacheKey());
                return;
            }
        }
        if (collectionItemView != null && collectionItemView.getPersistentId() != 0) {
            if (z10) {
                collectionItemView.setImageUrl(null, artworkVariantType2);
            }
            EnumC11551N.INSTANCE.m15832y(collectionItemView, artworkVariantType2);
            return;
        }
        if (collectionItemView != null && !collectionItemView.isInLibrary()) {
            interfaceC11819b.setScaleType(ImageView.ScaleType.FIT_XY);
            if (i10 != 0) {
                interfaceC11819b.setImageDrawable(context.getDrawable(i10));
                return;
            }
            return;
        }
        if (interfaceC11819b instanceof CustomImageView) {
            CustomImageView customImageView = (CustomImageView) interfaceC11819b;
            if (customImageView.getRoundedCornerRadius() > 0.0f) {
                if (customImageView.getBackgroundColor() == -1) {
                    customImageView.setBackgroundColor(C15493F.m19330j(context.getColor(R.color.artwork_background_color)));
                }
                if (i10 == 0) {
                    return;
                }
                ComponentCallbacks2C16267c.m20094d(context).mo9596r(Integer.valueOf(i10)).mo9562a(new C8488h().m10977E(new C2362g(new C5103r(), new C5111z((int) customImageView.getRoundedCornerRadius())), true)).m20109O(customImageView);
                return;
            }
        }
        if (i10 != 0) {
            Drawable drawable = context.getDrawable(i10);
            interfaceC11819b.setScaleType(ImageView.ScaleType.FIT_XY);
            interfaceC11819b.setImageDrawable(drawable);
        }
    }
}
