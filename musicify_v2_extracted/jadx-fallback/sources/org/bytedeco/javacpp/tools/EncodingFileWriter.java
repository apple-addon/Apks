package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class EncodingFileWriter extends java.io.OutputStreamWriter {
    java.lang.String newline;

    public EncodingFileWriter(java.io.File r2, java.lang.String r3) throws java.io.IOException {
            r1 = this;
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r2)
            r1.<init>(r0)
            java.lang.String r2 = "\n"
            r1.newline = r2
            if (r3 == 0) goto L10
            r1.newline = r3
        L10:
            return
    }

    public EncodingFileWriter(java.io.File r2, java.lang.String r3, java.lang.String r4) throws java.io.IOException {
            r1 = this;
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r2)
            r1.<init>(r0, r3)
            java.lang.String r2 = "\n"
            r1.newline = r2
            if (r4 == 0) goto L10
            r1.newline = r4
        L10:
            return
    }

    @Override // java.io.Writer, java.lang.Appendable
    public java.io.Writer append(java.lang.CharSequence r3) throws java.io.IOException {
            r2 = this;
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "\n"
            java.lang.String r1 = r2.newline
            java.lang.String r3 = r3.replace(r0, r1)
            java.lang.String r0 = "\\u"
            java.lang.String r1 = "\\u005Cu"
            java.lang.String r3 = r3.replace(r0, r1)
            java.io.Writer r2 = super.append(r3)
            return r2
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ java.lang.Appendable append(java.lang.CharSequence r1) throws java.io.IOException {
            r0 = this;
            java.io.Writer r0 = r0.append(r1)
            return r0
    }
}
