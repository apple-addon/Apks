package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.apache.maven.plugins.annotations.Mojo(defaultPhase = org.apache.maven.plugins.annotations.LifecyclePhase.NONE, name = "clear", requiresProject = false)
public class ClearMojo extends org.apache.maven.plugin.AbstractMojo {
    public ClearMojo() {
            r0 = this;
            r0.<init>()
            return
    }

    public void execute() throws org.apache.maven.plugin.MojoExecutionException {
            r1 = this;
            org.bytedeco.javacpp.Loader.clearCacheDir()     // Catch: java.io.IOException -> L4
            return
        L4:
            r1 = move-exception
            org.apache.maven.plugin.MojoExecutionException r0 = new org.apache.maven.plugin.MojoExecutionException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
