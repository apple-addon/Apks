package com.apple.android.music.room;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.mediaapi.models.EditorialElement;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f48633a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p054c8.b f48634b = new p054c8.b(new p054c8.c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f48635c = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v9) {
            kotlin.jvm.internal.l.g(v9, "v");
            if (v9 instanceof RecyclerView) {
                h hVar = h.this;
                hVar.getClass();
                hVar.f48633a.add(v9);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v9) {
            kotlin.jvm.internal.l.g(v9, "v");
            if (v9 instanceof RecyclerView) {
                h hVar = h.this;
                hVar.getClass();
                hVar.f48633a.remove(v9);
            }
        }
    }

    public static void a(EditorialElement element, int i10) {
        kotlin.jvm.internal.l.g(element, "element");
        com.apple.android.music.metrics.c.c(element, null, i10, "shelf", null, null, 112);
    }
}
