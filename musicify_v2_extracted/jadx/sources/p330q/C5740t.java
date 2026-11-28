package p330q;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import p468x2.C6759c;
import p468x2.E;

/* JADX INFO: renamed from: q.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5740t {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        C6759c.b aVar;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                aVar = new C6759c.a(clipData, 3);
            } else {
                C6759c.C0883c c0883c = new C6759c.C0883c();
                c0883c.f82844a = clipData;
                c0883c.f82845b = 3;
                aVar = c0883c;
            }
            E.h(textView, aVar.build());
            return true;
        } finally {
            textView.endBatchEdit();
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        C6759c.b aVar;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            aVar = new C6759c.a(clipData, 3);
        } else {
            C6759c.C0883c c0883c = new C6759c.C0883c();
            c0883c.f82844a = clipData;
            c0883c.f82845b = 3;
            aVar = c0883c;
        }
        E.h(view, aVar.build());
        return true;
    }
}
