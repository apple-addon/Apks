package com.apple.android.music.common;

import F.C1093a;
import Rc.C1885e;
import android.graphics.Bitmap;
import com.apple.android.music.common.views.InterfaceC3539f0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements p037bd.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p015ad.h f40459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String[] f40460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CustomImageView f40461c;

    public H(CustomImageView customImageView, p015ad.h hVar, String[] strArr) {
        this.f40461c = customImageView;
        this.f40459a = hVar;
        this.f40460b = strArr;
    }

    @Override // p037bd.h
    public final void c(int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        for (Ic.m mVar : (C1093a.e) this.f40459a.f29006y.values()) {
            if (mVar instanceof Rc.f) {
                arrayList.add((Rc.f) mVar);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        CustomImageView customImageView = this.f40461c;
        if (!zIsEmpty) {
            customImageView.setExtraImageLoadCallback(new a(arrayList, i10, i11));
        }
        customImageView.getFourUpLayer().b(customImageView, i10, i11, this.f40460b);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC3539f0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f40462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f40463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f40464c;

        public a(ArrayList arrayList, int i10, int i11) {
            this.f40462a = arrayList;
            this.f40463b = i10;
            this.f40464c = i11;
        }

        @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
        public final void c() {
            H.this.f40461c.setExtraImageLoadCallback(null);
        }

        @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
        public final void d(Bitmap bitmap) {
            H h3 = H.this;
            h3.f40461c.setExtraImageLoadCallback(null);
            Kc.v<Bitmap> vVarD = C1885e.d(com.bumptech.glide.c.a(h3.f40461c.getContext()).f52344a, bitmap);
            Iterator it = this.f40462a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                CustomImageView customImageView = h3.f40461c;
                if (!zHasNext) {
                    customImageView.setImageBitmap(vVarD.get());
                    return;
                }
                vVarD = ((Rc.f) it.next()).a(customImageView.getContext(), vVarD, this.f40463b, this.f40464c);
            }
        }

        @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
        public final void invalidate(int i10, int i11, int i12, int i13) {
        }
    }
}
