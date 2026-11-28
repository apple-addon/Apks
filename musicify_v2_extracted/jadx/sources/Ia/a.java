package Ia;

import J4.C1483x;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.p;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.C;
import com.airbnb.epoxy.J;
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
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends C<AbstractC3245w> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f7549h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b.a f7550j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b.a aVar, c cVar) {
        super(null, AbstractC3245w.class);
        this.f7550j = aVar;
        this.f7549h = cVar;
    }

    @Override // com.airbnb.epoxy.C
    public final void D(int i10, int i11, View view, AbstractC3245w abstractC3245w) {
        boolean z10;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        c cVar = this.f7549h;
        Drawable drawable = d.f7557a;
        cVar.f7555c = true;
        MediaEntity mediaEntityA = d.a.a(abstractC3245w);
        Ha.a aVar = cVar.f7556d;
        if (i11 != 4) {
            C1483x c1483x = p182ia.a.f59746f;
            if (c1483x != null) {
                Bundle bundleG = c1483x.g();
                l.f(bundleG, "getSessionExtras(...)");
                z10 = bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION);
            } else {
                z10 = false;
            }
            if (z10) {
                if (aVar != null) {
                    aVar.onAddToQueueItemActionSwiped(mediaEntityA, i10);
                    return;
                }
                return;
            } else {
                if (aVar != null) {
                    aVar.onPlayNextItemActionSwiped(mediaEntityA, i10);
                    return;
                }
                return;
            }
        }
        if ((mediaEntityA != null ? mediaEntityA.getLibraryAttributes() : null) == null || !((libraryAttributes = mediaEntityA.getLibraryAttributes()) == null || libraryAttributes.getInMyLibrary())) {
            if (aVar != null) {
                aVar.onAddToLibraryItemActionSwiped(mediaEntityA, i10);
                return;
            }
            return;
        }
        LibraryAttributes libraryAttributes3 = mediaEntityA.getLibraryAttributes();
        if (libraryAttributes3 != null && libraryAttributes3.getIsDownloaded()) {
            if (aVar != null) {
                aVar.onDeleteFromLibraryItemActionSwiped(mediaEntityA, i10);
                return;
            }
            return;
        }
        LibraryAttributes libraryAttributes4 = mediaEntityA.getLibraryAttributes();
        if (libraryAttributes4 == null || !libraryAttributes4.getInMyLibrary() || (libraryAttributes2 = mediaEntityA.getLibraryAttributes()) == null || libraryAttributes2.getIsDownloaded() || aVar == null) {
            return;
        }
        aVar.onDownloadItemActionSwiped(mediaEntityA, i10);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    @Override // com.airbnb.epoxy.C
    public final void E(AbstractC3245w abstractC3245w, View view, float f10, Canvas canvas) {
        boolean z10;
        int i10;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        Drawable drawable;
        LibraryAttributes libraryAttributes3;
        LibraryAttributes libraryAttributes4;
        c cVar = this.f7549h;
        Drawable drawable2 = d.f7557a;
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x != null) {
            Bundle bundleG = c1483x.g();
            l.f(bundleG, "getSessionExtras(...)");
            z10 = bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION);
        } else {
            z10 = false;
        }
        if (cVar.f7555c) {
            return;
        }
        float fAbs = Math.abs(f10);
        ColorDrawable colorDrawable = cVar.f7553a;
        if (fAbs == 1.0f) {
            if (view != null) {
                colorDrawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            cVar.f7555c = true;
        } else {
            cVar.f7555c = false;
            if (f10 < 0.0f) {
                if (view != null) {
                    MediaEntity mediaEntityA = d.a.a(abstractC3245w);
                    if (mediaEntityA == null) {
                        i10 = 0;
                    } else if (mediaEntityA.getLibraryAttributes() == null || !((libraryAttributes = mediaEntityA.getLibraryAttributes()) == null || libraryAttributes.getInMyLibrary())) {
                        i10 = R.color.swipe_add_action_bg;
                    } else {
                        LibraryAttributes libraryAttributes5 = mediaEntityA.getLibraryAttributes();
                        if (libraryAttributes5 == null || !libraryAttributes5.getIsDownloaded()) {
                            LibraryAttributes libraryAttributes6 = mediaEntityA.getLibraryAttributes();
                            if (libraryAttributes6 == null || !libraryAttributes6.getInMyLibrary() || (libraryAttributes2 = mediaEntityA.getLibraryAttributes()) == null || libraryAttributes2.getIsDownloaded()) {
                                i10 = 0;
                            } else {
                                i10 = R.color.swipe_download_action_bg;
                            }
                        } else {
                            i10 = R.color.swipe_delete_action_bg;
                        }
                    }
                    if (i10 != 0) {
                        l.e(colorDrawable, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                        colorDrawable.setColor(view.getContext().getColor(i10));
                    }
                    colorDrawable.setBounds(view.getRight() - ((int) (Math.abs(f10) * view.getRight())), view.getTop(), view.getRight(), view.getBottom());
                }
            } else if (view != null) {
                int color = z10 ? view.getContext().getColor(R.color.swipe_play_last_action_bg) : view.getContext().getColor(R.color.swipe_play_next_action_bg);
                l.e(colorDrawable, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                colorDrawable.setColor(color);
                colorDrawable.setBounds(view.getLeft(), view.getTop(), view.getLeft() + ((int) (Math.abs(f10) * view.getRight())), view.getBottom());
            }
        }
        if (canvas != null) {
            colorDrawable.draw(canvas);
        }
        MediaEntity mediaEntityA2 = d.a.a(abstractC3245w);
        if (f10 < 0.0f) {
            drawable = null;
            if ((mediaEntityA2 != null ? mediaEntityA2.getLibraryAttributes() : null) == null || !((libraryAttributes3 = mediaEntityA2.getLibraryAttributes()) == null || libraryAttributes3.getInMyLibrary())) {
                drawable = d.f7558b;
            } else {
                LibraryAttributes libraryAttributes7 = mediaEntityA2.getLibraryAttributes();
                if (libraryAttributes7 == null || !libraryAttributes7.getIsDownloaded()) {
                    LibraryAttributes libraryAttributes8 = mediaEntityA2.getLibraryAttributes();
                    if (libraryAttributes8 != null && libraryAttributes8.getInMyLibrary() && (libraryAttributes4 = mediaEntityA2.getLibraryAttributes()) != null && !libraryAttributes4.getIsDownloaded()) {
                        drawable = d.f7559c;
                    }
                } else {
                    drawable = d.f7557a;
                }
            }
        } else {
            drawable = z10 ? d.f7561e : d.f7560d;
        }
        int bottom = (view != null ? view.getBottom() : 0) - (view != null ? view.getTop() : 0);
        int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
        int intrinsicWidth2 = drawable != null ? drawable.getIntrinsicWidth() : 0;
        int iA = G3.f.a(bottom, intrinsicWidth2, 2, view != null ? view.getTop() : 0);
        int i11 = intrinsicWidth2 + iA;
        int i12 = cVar.f7554b;
        if (f10 < 0.0f) {
            int right = ((view != null ? view.getRight() : 0) - ((int) (Math.abs(f10) * (view != null ? view.getRight() : 0)))) + i12;
            int i13 = intrinsicWidth + right;
            if (drawable != null) {
                drawable.setBounds(right, iA, i13, i11);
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
            drawable.setBounds(i14, iA, left, i11);
        }
        if (drawable != null) {
            drawable.setTint(-1);
        }
        if (canvas == null || drawable == null) {
            return;
        }
        drawable.draw(canvas);
    }

    @Override // com.airbnb.epoxy.C
    public final void G(AbstractC3245w abstractC3245w, View view, int i10) {
        this.f7549h.f7555c = false;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final float h(float f10) {
        return f10 * 20.0f;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final float j(float f10) {
        return f10 * 0.01f;
    }

    @Override // com.airbnb.epoxy.I
    public final float v(J j10) {
        return 0.65f;
    }

    @Override // com.airbnb.epoxy.C
    public final void x(AbstractC3245w abstractC3245w, View view) {
        Drawable drawable = d.f7557a;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    @Override // com.airbnb.epoxy.C
    public final boolean y(AbstractC3245w<?> abstractC3245w) {
        boolean z10;
        int contentType;
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        LibraryAttributes libraryAttributes3;
        LibraryAttributes libraryAttributes4;
        Map<String, Offer> offers;
        ArrayList arrayList = this.f7550j.f7552a;
        if (arrayList.size() == 1 ? this.f37364e.isInstance(abstractC3245w) : arrayList.contains(abstractC3245w.getClass())) {
            Drawable drawable = d.f7557a;
            MediaEntity mediaEntityA = d.a.a(abstractC3245w);
            if (mediaEntityA == null || !((contentType = mediaEntityA.getContentType()) == 1 || contentType == 2 || contentType == 30 || contentType == 27)) {
                z10 = false;
            } else {
                Attributes attributes = mediaEntityA.getAttributes();
                LibraryAttributes libraryAttributes5 = mediaEntityA.getLibraryAttributes();
                boolean zContainsKey = (attributes == null || (offers = attributes.getOffers()) == null) ? false : offers.containsKey(OfferKt.SUBSCRIPTION_OFFER);
                boolean z11 = (attributes != null ? attributes.getPlayParams() : null) != null;
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes5 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes5 : null;
                boolean isAvailable = itemLibraryAttributes != null ? itemLibraryAttributes.getIsAvailable() : false;
                if ((zContainsKey || z11 || isAvailable) && (mediaEntityA.getLibraryAttributes() == null || (!((libraryAttributes = mediaEntityA.getLibraryAttributes()) == null || libraryAttributes.getInMyLibrary()) || (((libraryAttributes2 = mediaEntityA.getLibraryAttributes()) != null && libraryAttributes2.getIsDownloaded()) || !((libraryAttributes3 = mediaEntityA.getLibraryAttributes()) == null || !libraryAttributes3.getInMyLibrary() || (libraryAttributes4 = mediaEntityA.getLibraryAttributes()) == null || libraryAttributes4.getIsDownloaded()))))) {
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

    @Override // com.airbnb.epoxy.InterfaceC3230g
    public final int z() {
        C1483x c1483x = p182ia.a.f59746f;
        return p.d.n(0, c1483x != null ? c1483x.g().getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE) : false ? 12 : 4);
    }

    @Override // com.airbnb.epoxy.C
    public final void F() {
    }
}
