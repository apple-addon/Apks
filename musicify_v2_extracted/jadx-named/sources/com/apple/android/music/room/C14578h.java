package com.apple.android.music.room;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.metrics.C13332c;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p579c8.C10151b;
import p579c8.C10152c;

/* JADX INFO: renamed from: com.apple.android.music.room.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14578h {

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f49994a = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    public final C10151b f49995b = new C10151b(new C10152c());

    /* JADX INFO: renamed from: c */
    public final a f49996c = new a();

    /* JADX INFO: renamed from: com.apple.android.music.room.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v9) {
            C19981l.m26525g(v9, "v");
            if (v9 instanceof RecyclerView) {
                C14578h c14578h = C14578h.this;
                c14578h.getClass();
                c14578h.f49994a.add(v9);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v9) {
            C19981l.m26525g(v9, "v");
            if (v9 instanceof RecyclerView) {
                C14578h c14578h = C14578h.this;
                c14578h.getClass();
                c14578h.f49994a.remove(v9);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18852a(EditorialElement element, int i10) {
        C19981l.m26525g(element, "element");
        C13332c.m16932c(element, null, i10, "shelf", null, null, 112);
    }
}
