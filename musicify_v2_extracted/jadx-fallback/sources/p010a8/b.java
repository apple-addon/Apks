package p010a8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static void a(android.content.Context r5, android.view.View r6, java.util.ArrayList r7, a8.d.a r8) {
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r5)
            r1 = 2131559725(0x7f0d052d, float:1.8744802E38)
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r2)
            android.widget.PopupWindow r1 = new android.widget.PopupWindow
            r2 = -2
            r3 = 1
            r1.<init>(r0, r2, r2, r3)
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            android.content.res.Resources r5 = r5.getResources()
            r4 = 2131099698(0x7f060032, float:1.7811757E38)
            int r5 = r5.getColor(r4)
            r2.<init>(r5)
            r1.setBackgroundDrawable(r2)
            r1.setOutsideTouchable(r3)
            r5 = 1092616192(0x41200000, float:10.0)
            r1.setElevation(r5)
            r1.setTouchable(r3)
            r1.setFocusable(r3)
            r1.setOutsideTouchable(r3)
            r5 = 2131364153(0x7f0a0939, float:1.8348135E38)
            android.view.View r5 = r0.findViewById(r5)
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r0.<init>(r3)
            r5.setLayoutManager(r0)
            a8.d r0 = new a8.d
            r0.<init>(r6, r7, r8, r1)
            r5.setAdapter(r0)
            int r5 = r6.getHeight()
            int r5 = -r5
            r7 = 0
            r1.showAsDropDown(r6, r7, r5)
            return
    }
}
