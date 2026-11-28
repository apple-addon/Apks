package p821q;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import p943x2.C24861E;
import p943x2.C24881c;

/* JADX INFO: renamed from: q.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21722t {
    /* JADX INFO: renamed from: a */
    public static boolean m28426a(DragEvent dragEvent, TextView textView, Activity activity) {
        C24881c.b aVar;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                aVar = new C24881c.a(clipData, 3);
            } else {
                C24881c.c cVar = new C24881c.c();
                cVar.f84693a = clipData;
                cVar.f84694b = 3;
                aVar = cVar;
            }
            C24861E.m30923h(textView, aVar.build());
            return true;
        } finally {
            textView.endBatchEdit();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m28427b(DragEvent dragEvent, View view, Activity activity) {
        C24881c.b aVar;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            aVar = new C24881c.a(clipData, 3);
        } else {
            C24881c.c cVar = new C24881c.c();
            cVar.f84693a = clipData;
            cVar.f84694b = 3;
            aVar = cVar;
        }
        C24861E.m30923h(view, aVar.build());
        return true;
    }
}
