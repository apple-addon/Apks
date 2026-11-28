package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c extends androidx.fragment.app.DialogFragment implements android.app.DatePickerDialog.OnDateSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I3.C1304z f41540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.Date f41541b;

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r10) {
            r9 = this;
            java.util.Date r10 = r9.f41541b
            r0 = 5
            r1 = 2
            r2 = 1
            if (r10 != 0) goto L1b
            java.util.Calendar r10 = java.util.Calendar.getInstance()
            int r2 = r10.get(r2)
            int r1 = r10.get(r1)
            int r10 = r10.get(r0)
        L17:
            r8 = r10
            r7 = r1
            r6 = r2
            goto L31
        L1b:
            java.util.Calendar r10 = java.util.Calendar.getInstance()
            java.util.Date r3 = r9.f41541b
            r10.setTime(r3)
            int r2 = r10.get(r2)
            int r1 = r10.get(r1)
            int r10 = r10.get(r0)
            goto L17
        L31:
            android.app.DatePickerDialog r3 = new android.app.DatePickerDialog
            androidx.fragment.app.t r4 = r9.getActivity()
            r5 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(android.widget.DatePicker r1, int r2, int r3, int r4) {
            r0 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r3 = r3 + 1
            r1.append(r3)
            java.lang.String r3 = "/"
            r1.append(r3)
            r1.append(r4)
            java.lang.String r1 = C3.c0.a(r2, r3, r1)
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.lang.String r3 = "MM/dd/yyyy"
            r2.<init>(r3)
            java.util.Date r1 = r2.parse(r1)     // Catch: java.text.ParseException -> L34
            java.util.Objects.toString(r1)     // Catch: java.text.ParseException -> L34
            I3.z r0 = r0.f41540a     // Catch: java.text.ParseException -> L34
            r0.getClass()     // Catch: java.text.ParseException -> L34
            int r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment.f43318e     // Catch: java.text.ParseException -> L34
            if (r1 == 0) goto L34
            java.lang.Object r0 = r0.f7189a     // Catch: java.text.ParseException -> L34
            b0.D1 r0 = (p024b0.D1) r0     // Catch: java.text.ParseException -> L34
            r0.invoke(r1)     // Catch: java.text.ParseException -> L34
        L34:
            return
    }
}
