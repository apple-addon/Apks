package com.apple.android.music.common;

import android.widget.ImageView;
import androidx.lifecycle.InterfaceC9141K;
import bi.C10075n;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p619e9.C18259a;
import p709j7.EnumC19326a;
import p829q8.C21972G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00192\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/common/MLArtworkObserver;", "Landroidx/lifecycle/K;", "", "", "Landroid/widget/ImageView;", "view", "Lcom/apple/android/music/model/CollectionItemView;", LookupType.ITEM, "Lj7/a;", "cropType", "<init>", "(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;)V", "value", "", "onChanged", "([Ljava/lang/String;)V", "Landroid/widget/ImageView;", "getView", "()Landroid/widget/ImageView;", "Lcom/apple/android/music/model/CollectionItemView;", "getItem", "()Lcom/apple/android/music/model/CollectionItemView;", "Lj7/a;", "getCropType", "()Lj7/a;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MLArtworkObserver implements InterfaceC9141K<String[]> {
    public static final int $stable = 8;
    private static final String TAG = "MLArtworkObserver";
    private final EnumC19326a cropType;
    private final CollectionItemView item;
    private final ImageView view;

    public MLArtworkObserver(ImageView view, CollectionItemView item, EnumC19326a cropType) {
        C19981l.m26525g(view, "view");
        C19981l.m26525g(item, "item");
        C19981l.m26525g(cropType, "cropType");
        this.view = view;
        this.item = item;
        this.cropType = cropType;
    }

    public final EnumC19326a getCropType() {
        return this.cropType;
    }

    public final CollectionItemView getItem() {
        return this.item;
    }

    public final ImageView getView() {
        return this.view;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public void onChanged(String[] value) {
        String[] strArr;
        Integer numValueOf;
        this.item.getTitle();
        if (value != null) {
            strArr = value;
            C10075n.m14368b0(strArr, ", ", null, null, null, 62);
        } else {
            strArr = value;
        }
        String str = (strArr == null || strArr.length != 1) ? null : strArr[0];
        if (strArr != null) {
            int i10 = 0;
            for (String str2 : strArr) {
                if (str2 != null) {
                    i10++;
                }
            }
            numValueOf = Integer.valueOf(i10);
        } else {
            numValueOf = null;
        }
        C21972G0.m28622m(new C18259a(), this.view, str, this.item, this.cropType, null, (numValueOf == null || numValueOf.intValue() <= 1) ? null : strArr, 0, null, 0.0f, ArtworkVariantType.DEFAULT);
    }
}
