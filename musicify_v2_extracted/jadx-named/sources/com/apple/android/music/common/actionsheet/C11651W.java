package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11651W extends CommonHeaderCollectionItem {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f42094a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11651W(String str, String str2) {
        super(str);
        this.f42094a = str2;
    }

    @Override // com.apple.android.music.model.CommonHeaderCollectionItem, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final Drawable getIconDrawable() {
        int i10;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        String str = this.f42094a;
        if (C19981l.m26521c(str, "copyLink")) {
            i10 = R.drawable.ic_actionsheet_copylink;
        } else {
            i10 = C19981l.m26521c(str, "reportConcern") ? R.drawable.ic_actionsheet_report : R.drawable.ic_actionsheet_more;
        }
        return contextM15193a.getDrawable(i10);
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getId() {
        return this.f42094a;
    }
}
