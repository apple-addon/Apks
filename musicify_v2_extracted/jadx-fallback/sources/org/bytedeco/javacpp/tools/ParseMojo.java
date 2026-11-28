package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.apache.maven.plugins.annotations.Mojo(defaultPhase = org.apache.maven.plugins.annotations.LifecyclePhase.GENERATE_SOURCES, name = "parse", threadSafe = true)
public class ParseMojo extends org.bytedeco.javacpp.tools.BuildMojo {
    public ParseMojo() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // org.bytedeco.javacpp.tools.BuildMojo
    public void execute() throws org.apache.maven.plugin.MojoExecutionException {
            r1 = this;
            r0 = 0
            r1.generate = r0
            super.execute()
            return
    }
}
