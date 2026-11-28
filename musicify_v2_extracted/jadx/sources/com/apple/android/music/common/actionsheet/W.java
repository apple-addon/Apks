package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.CommonHeaderCollectionItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W extends CommonHeaderCollectionItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f40903a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(String str, String str2) {
        super(str);
        this.f40903a = str2;
    }

    @Override // com.apple.android.music.model.CommonHeaderCollectionItem, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final Drawable getIconDrawable() {
        int i10;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        String str = this.f40903a;
        if (kotlin.jvm.internal.l.c(str, "copyLink")) {
            i10 = R.drawable.ic_actionsheet_copylink;
        } else {
            i10 = kotlin.jvm.internal.l.c(str, "reportConcern") ? R.drawable.ic_actionsheet_report : R.drawable.ic_actionsheet_more;
        }
        return contextA.getDrawable(i10);
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getId() {
        return this.f40903a;
    }
}
