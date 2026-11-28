package com.google.android.material.datepicker;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f54631b;

    public F(G g10, int i10) {
        this.f54631b = g10;
        this.f54630a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        G g10 = this.f54631b;
        v vVarA = v.a(this.f54630a, g10.f54632d.f54673f.f54733b);
        j<?> jVar = g10.f54632d;
        C4843a c4843a = jVar.f54671d;
        v vVar = c4843a.f54636a;
        Calendar calendar = vVar.f54732a;
        Calendar calendar2 = vVarA.f54732a;
        if (calendar2.compareTo(calendar) < 0) {
            vVarA = vVar;
        } else {
            v vVar2 = c4843a.f54637b;
            if (calendar2.compareTo(vVar2.f54732a) > 0) {
                vVarA = vVar2;
            }
        }
        jVar.e1(vVarA);
        jVar.f1(j.d.DAY);
    }
}
