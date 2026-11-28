package p181Ia;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.C9447p;
import com.airbnb.epoxy.AbstractC10378C;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.playback.MediaSessionConstants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p133G3.C1491f;
import p160Ha.InterfaceC1910a;
import p196J4.C2806x;
import p692ia.C19132a;

/* JADX INFO: renamed from: Ia.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2344a extends AbstractC10378C<AbstractC10469w> {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C2346c f7629h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC2345b.a f7630j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2344a(AbstractC2345b.a aVar, C2346c c2346c) {
        super(null, AbstractC10469w.class);
        this.f7630j = aVar;
        this.f7629h = c2346c;
    }

    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: D */
    public final void mo3711D(int i10, int i11, View view, AbstractC10469w abstractC10469w) {
        boolean z10;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        C2346c c2346c = this.f7629h;
        Drawable drawable = C2347d.f7637a;
        c2346c.f7635c = true;
        MediaEntity mediaEntityM3721a = C2347d.a.m3721a(abstractC10469w);
        InterfaceC1910a interfaceC1910a = c2346c.f7636d;
        if (i11 != 4) {
            C2806x c2806x = C19132a.f61314f;
            if (c2806x != null) {
                Bundle bundleM4108g = c2806x.m4108g();
                C19981l.m26524f(bundleM4108g, "getSessionExtras(...)");
                z10 = bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION);
            } else {
                z10 = false;
            }
            if (z10) {
                if (interfaceC1910a != null) {
                    interfaceC1910a.onAddToQueueItemActionSwiped(mediaEntityM3721a, i10);
                    return;
                }
                return;
            } else {
                if (interfaceC1910a != null) {
                    interfaceC1910a.onPlayNextItemActionSwiped(mediaEntityM3721a, i10);
                    return;
                }
                return;
            }
        }
        if ((mediaEntityM3721a != null ? mediaEntityM3721a.getLibraryAttributes() : null) == null || !((libraryAttributes = mediaEntityM3721a.getLibraryAttributes()) == null || libraryAttributes.getInMyLibrary())) {
            if (interfaceC1910a != null) {
                interfaceC1910a.onAddToLibraryItemActionSwiped(mediaEntityM3721a, i10);
                return;
            }
            return;
        }
        LibraryAttributes libraryAttributes3 = mediaEntityM3721a.getLibraryAttributes();
        if (libraryAttributes3 != null && libraryAttributes3.getIsDownloaded()) {
            if (interfaceC1910a != null) {
                interfaceC1910a.onDeleteFromLibraryItemActionSwiped(mediaEntityM3721a, i10);
                return;
            }
            return;
        }
        LibraryAttributes libraryAttributes4 = mediaEntityM3721a.getLibraryAttributes();
        if (libraryAttributes4 == null || !libraryAttributes4.getInMyLibrary() || (libraryAttributes2 = mediaEntityM3721a.getLibraryAttributes()) == null || libraryAttributes2.getIsDownloaded() || interfaceC1910a == null) {
            return;
        }
        interfaceC1910a.onDownloadItemActionSwiped(mediaEntityM3721a, i10);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: E */
    public final void mo3712E(AbstractC10469w abstractC10469w, View view, float f10, Canvas canvas) {
        boolean z10;
        int i10;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        Drawable drawable;
        LibraryAttributes libraryAttributes3;
        LibraryAttributes libraryAttributes4;
        C2346c c2346c = this.f7629h;
        Drawable drawable2 = C2347d.f7637a;
        C2806x c2806x = C19132a.f61314f;
        if (c2806x != null) {
            Bundle bundleM4108g = c2806x.m4108g();
            C19981l.m26524f(bundleM4108g, "getSessionExtras(...)");
            z10 = bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION);
        } else {
            z10 = false;
        }
        if (c2346c.f7635c) {
            return;
        }
        float fAbs = Math.abs(f10);
        ColorDrawable colorDrawable = c2346c.f7633a;
        if (fAbs == 1.0f) {
            if (view != null) {
                colorDrawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            c2346c.f7635c = true;
        } else {
            c2346c.f7635c = false;
            if (f10 < 0.0f) {
                if (view != null) {
                    MediaEntity mediaEntityM3721a = C2347d.a.m3721a(abstractC10469w);
                    if (mediaEntityM3721a == null) {
                        i10 = 0;
                    } else if (mediaEntityM3721a.getLibraryAttributes() == null || !((libraryAttributes = mediaEntityM3721a.getLibraryAttributes()) == null || libraryAttributes.getInMyLibrary())) {
                        i10 = R.color.swipe_add_action_bg;
                    } else {
                        LibraryAttributes libraryAttributes5 = mediaEntityM3721a.getLibraryAttributes();
                        if (libraryAttributes5 == null || !libraryAttributes5.getIsDownloaded()) {
                            LibraryAttributes libraryAttributes6 = mediaEntityM3721a.getLibraryAttributes();
                            if (libraryAttributes6 == null || !libraryAttributes6.getInMyLibrary() || (libraryAttributes2 = mediaEntityM3721a.getLibraryAttributes()) == null || libraryAttributes2.getIsDownloaded()) {
                                i10 = 0;
                            } else {
                                i10 = R.color.swipe_download_action_bg;
                            }
                        } else {
                            i10 = R.color.swipe_delete_action_bg;
                        }
                    }
                    if (i10 != 0) {
                        C19981l.m26523e(colorDrawable, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                        colorDrawable.setColor(view.getContext().getColor(i10));
                    }
                    colorDrawable.setBounds(view.getRight() - ((int) (Math.abs(f10) * view.getRight())), view.getTop(), view.getRight(), view.getBottom());
                }
            } else if (view != null) {
                int color = z10 ? view.getContext().getColor(R.color.swipe_play_last_action_bg) : view.getContext().getColor(R.color.swipe_play_next_action_bg);
                C19981l.m26523e(colorDrawable, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                colorDrawable.setColor(color);
                colorDrawable.setBounds(view.getLeft(), view.getTop(), view.getLeft() + ((int) (Math.abs(f10) * view.getRight())), view.getBottom());
            }
        }
        if (canvas != null) {
            colorDrawable.draw(canvas);
        }
        MediaEntity mediaEntityM3721a2 = C2347d.a.m3721a(abstractC10469w);
        if (f10 < 0.0f) {
            drawable = null;
            if ((mediaEntityM3721a2 != null ? mediaEntityM3721a2.getLibraryAttributes() : null) == null || !((libraryAttributes3 = mediaEntityM3721a2.getLibraryAttributes()) == null || libraryAttributes3.getInMyLibrary())) {
                drawable = C2347d.f7638b;
            } else {
                LibraryAttributes libraryAttributes7 = mediaEntityM3721a2.getLibraryAttributes();
                if (libraryAttributes7 == null || !libraryAttributes7.getIsDownloaded()) {
                    LibraryAttributes libraryAttributes8 = mediaEntityM3721a2.getLibraryAttributes();
                    if (libraryAttributes8 != null && libraryAttributes8.getInMyLibrary() && (libraryAttributes4 = mediaEntityM3721a2.getLibraryAttributes()) != null && !libraryAttributes4.getIsDownloaded()) {
                        drawable = C2347d.f7639c;
                    }
                } else {
                    drawable = C2347d.f7637a;
                }
            }
        } else {
            drawable = z10 ? C2347d.f7641e : C2347d.f7640d;
        }
        int bottom = (view != null ? view.getBottom() : 0) - (view != null ? view.getTop() : 0);
        int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
        int intrinsicWidth2 = drawable != null ? drawable.getIntrinsicWidth() : 0;
        int iM2560a = C1491f.m2560a(bottom, intrinsicWidth2, 2, view != null ? view.getTop() : 0);
        int i11 = intrinsicWidth2 + iM2560a;
        int i12 = c2346c.f7634b;
        if (f10 < 0.0f) {
            int right = ((view != null ? view.getRight() : 0) - ((int) (Math.abs(f10) * (view != null ? view.getRight() : 0)))) + i12;
            int i13 = intrinsicWidth + right;
            if (drawable != null) {
                drawable.setBounds(right, iM2560a, i13, i11);
            }
            if (canvas == null || drawable == null) {
                return;
            }
            drawable.draw(canvas);
            return;
        }
        int left = ((view != null ? view.getLeft() : 0) + ((int) (Math.abs(f10) * (view != null ? view.getRight() : 0)))) - i12;
        int i14 = left - intrinsicWidth;
        if (drawable != null) {
            drawable.setBounds(i14, iM2560a, left, i11);
        }
        if (drawable != null) {
            drawable.setTint(-1);
        }
        if (canvas == null || drawable == null) {
            return;
        }
        drawable.draw(canvas);
    }

    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: G */
    public final void mo3714G(AbstractC10469w abstractC10469w, View view, int i10) {
        this.f7629h.f7635c = false;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: h */
    public final float mo3715h(float f10) {
        return f10 * 20.0f;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: j */
    public final float mo3716j(float f10) {
        return f10 * 0.01f;
    }

    @Override // com.airbnb.epoxy.AbstractC10391I
    /* JADX INFO: renamed from: v */
    public final float mo3717v(C10392J c10392j) {
        return 0.65f;
    }

    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: x */
    public final void mo3718x(AbstractC10469w abstractC10469w, View view) {
        Drawable drawable = C2347d.f7637a;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: y */
    public final boolean mo3719y(AbstractC10469w<?> abstractC10469w) {
        boolean z10;
        int contentType;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        LibraryAttributes libraryAttributes3;
        LibraryAttributes libraryAttributes4;
        Map<String, Offer> offers;
        ArrayList arrayList = this.f7630j.f7632a;
        if (arrayList.size() == 1 ? this.f37948e.isInstance(abstractC10469w) : arrayList.contains(abstractC10469w.getClass())) {
            Drawable drawable = C2347d.f7637a;
            MediaEntity mediaEntityM3721a = C2347d.a.m3721a(abstractC10469w);
            if (mediaEntityM3721a == null || !((contentType = mediaEntityM3721a.getContentType()) == 1 || contentType == 2 || contentType == 30 || contentType == 27)) {
                z10 = false;
            } else {
                Attributes attributes = mediaEntityM3721a.getAttributes();
                LibraryAttributes libraryAttributes5 = mediaEntityM3721a.getLibraryAttributes();
                boolean zContainsKey = (attributes == null || (offers = attributes.getOffers()) == null) ? false : offers.containsKey(OfferKt.SUBSCRIPTION_OFFER);
                boolean z11 = (attributes != null ? attributes.getPlayParams() : null) != null;
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes5 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes5 : null;
                boolean isAvailable = itemLibraryAttributes != null ? itemLibraryAttributes.getIsAvailable() : false;
                if ((zContainsKey || z11 || isAvailable) && (mediaEntityM3721a.getLibraryAttributes() == null || (!((libraryAttributes = mediaEntityM3721a.getLibraryAttributes()) == null || libraryAttributes.getInMyLibrary()) || (((libraryAttributes2 = mediaEntityM3721a.getLibraryAttributes()) != null && libraryAttributes2.getIsDownloaded()) || !((libraryAttributes3 = mediaEntityM3721a.getLibraryAttributes()) == null || !libraryAttributes3.getInMyLibrary() || (libraryAttributes4 = mediaEntityM3721a.getLibraryAttributes()) == null || libraryAttributes4.getIsDownloaded()))))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // com.airbnb.epoxy.InterfaceC10422g
    /* JADX INFO: renamed from: z */
    public final int mo3720z() {
        C2806x c2806x = C19132a.f61314f;
        return C9447p.d.m13766n(0, c2806x != null ? c2806x.m4108g().getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE) : false ? 12 : 4);
    }

    @Override // com.airbnb.epoxy.AbstractC10378C
    /* JADX INFO: renamed from: F */
    public final void mo3713F() {
    }
}
